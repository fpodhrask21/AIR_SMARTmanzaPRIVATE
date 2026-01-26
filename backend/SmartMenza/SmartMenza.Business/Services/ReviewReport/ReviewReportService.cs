using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.ReviewReport;
using SmartMenza.Data;
using SmartMenza.Data.Generic;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.ReviewReport
{
    public class ReviewReportService : IReviewReportService
    {
        private readonly SmartMenzaContext _context;
        private readonly IRepository<Data.Entities.ReviewReport> _repository;
        private readonly IRepository<Data.Entities.Review> _reviewRepository;
        private readonly IMapper _mapper;

        public ReviewReportService(SmartMenzaContext context, IRepository<Data.Entities.ReviewReport> repository, IRepository<Data.Entities.Review> reviewRepository, IMapper mapper)
        {
            _context = context;
            _repository = repository;
            _reviewRepository = reviewRepository;
            _mapper = mapper;
        }

        public async Task<ReviewReportDetailsDto> CreateReportAsync(ReviewReportCreateDto dto)
        {
            var review = await _reviewRepository.GetByIdAsync(dto.ReviewId);

            if (review == null)
            {
                return null;
                //throw new ArgumentException("The review being reported does not exist.");
            }

            var newReportEntity = _mapper.Map<Data.Entities.ReviewReport>(dto);

            _repository.Add(newReportEntity);
            await _repository.SaveAsync();

            return _mapper.Map<ReviewReportDetailsDto>(newReportEntity);
        }

        public async Task<List<ReviewReportDetailsDto>> GetAllReportsAsync()
        {
            var reports = await _repository.GetAll()
                .Include(r => r.ReporterUser)
                .Include(r => r.Review)
                .ToListAsync();

            return _mapper.Map<List<ReviewReportDetailsDto>>(reports);
        }

        public async Task<ReviewReportDetailsDto> GetReportByIdAsync(int reportId)
        {
            var report = await _repository.GetAll()
            .Include(r => r.ReporterUser)
            .Include(r => r.Review)
            .FirstOrDefaultAsync(r => r.Id == reportId);

            return _mapper.Map<ReviewReportDetailsDto>(report);
        }

        public async Task<List<ReviewReportDetailsDto>> GetPendingReportsAsync()
        {
            var reports = await _repository.GetAll()
                .Where(r => !r.IsResolved)
                .Include(r => r.ReporterUser)
                .Include(r => r.Review)
                .ToListAsync();

            return _mapper.Map<List<ReviewReportDetailsDto>>(reports);
        }

        public async Task<bool> RejectReportAsync(int reportId)
        {
            var report = await _repository.GetByIdAsync(reportId);

            if (report == null)
            {
                return false;
            }

            _repository.Delete(report);

            await _repository.SaveAsync();

            return true;
        }

        public async Task<bool> ResolveReportAsync(int reportId)
        {
            var report = await _repository.GetAll()
                .Include(r => r.Review)
                .FirstOrDefaultAsync(r => r.Id == reportId);

            if (report == null)
            {
                return false;
            }

            report.IsResolved = true;

            if (report.Review != null)
            {
                _context.Reviews.Attach(report.Review);
                _reviewRepository.Delete(report.Review);
            }

            _repository.Update(report);
            await _repository.SaveAsync(); //jer se koristi isti dbContext, promjene ce biti spremljene zajedno

            return true;
        }
    }
}
