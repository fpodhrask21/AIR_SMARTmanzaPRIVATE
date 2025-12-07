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
            var newReportEntity = _mapper.Map<Data.Entities.ReviewReport>(dto);

            _repository.Add(newReportEntity);
            await _repository.SaveAsync();

            return _mapper.Map<ReviewReportDetailsDto>(newReportEntity);
        }

        public async Task<IReadOnlyList<ReviewReportDetailsDto>> GetAllReportsAsync()
        {
            var reports = await _repository.GetAll()
                .Include(r => r.ReporterUser)
                .ToListAsync();

            return _mapper.Map<List<ReviewReportDetailsDto>>(reports).AsReadOnly();
        }

        public async Task<ReviewReportDetailsDto> GetReportByIdAsync(int reportId)
        {
            var report = await _repository.GetAll()
            .Include(r => r.ReporterUser)
            .Include(r => r.Review)
            .FirstOrDefaultAsync(r => r.Id == reportId);

            return _mapper.Map<ReviewReportDetailsDto>(report);
        }

        public async Task<IReadOnlyList<ReviewReportDetailsDto>> GetPendingReportsAsync()
        {
            var reports = await _repository.GetAll()
                .Where(r => !r.IsResolved)
                .ToListAsync();

            return _mapper.Map<List<ReviewReportDetailsDto>>(reports).AsReadOnly();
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
            var report = await _repository.GetByIdAsync(reportId);

            if (report == null)
            {
                return false;
            }

            var review = await _reviewRepository.GetByIdAsync(report.ReviewId);

            report.IsResolved = true;

            if (review != null)
            {
                _context.Reviews.Attach(review);
                _reviewRepository.Delete(review);
            }


            _repository.Update(report);
            await _repository.SaveAsync(); //jer se koristi isti dbContext, promjene ce biti spremljene zajedno

            return true;
        }
    }
}
