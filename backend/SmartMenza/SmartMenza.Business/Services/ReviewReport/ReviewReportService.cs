using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.ReviewReport;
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
        private readonly IRepository<Data.Entities.ReviewReport> _repository;
        private readonly IMapper _mapper;

        public ReviewReportService(IRepository<Data.Entities.ReviewReport> repository, IMapper mapper)
        {
            _repository = repository;
            _mapper = mapper;
        }

        public async Task<ReviewReportDto> CreateReportAsync(ReviewReportDto dto)
        {
            var existingReport = await _repository.GetByIdAsync(dto.Id);

            if (existingReport != null)
            {
                throw new InvalidOperationException("A report with the same ID already exists.");
            }

            var newReportEntity = _mapper.Map<Data.Entities.ReviewReport>(dto);

            _repository.Add(newReportEntity);
            await _repository.SaveAsync();

            return _mapper.Map<ReviewReportDto>(newReportEntity);
        }

        public async Task<IReadOnlyList<ReviewReportDetailsDto>> GetAllReportsAsync()
        {
            var reports = await _repository.GetAll()
                .Include(r => r.ReporterUser)
                .ToListAsync();

            return _mapper.Map<IReadOnlyList<ReviewReportDetailsDto>>(reports);
        }

        public async Task<ReviewReportDetailsDto?> GetReportByIdAsync(int reportId)
        {
            var report = await _repository.GetByIdAsync(reportId);

            return _mapper.Map<ReviewReportDetailsDto?>(report);
        }

        public async Task<IReadOnlyList<ReviewReportDto>> GetReportsForReviewAsync()
        {
            var reports = await _repository.GetAll()
                .Where(r => !r.IsResolved)
                .ToListAsync();

            return _mapper.Map<IReadOnlyList<ReviewReportDto>>(reports);
        }

        public async Task<bool> RejectReportAsync(int reportId)
        {
            var report = await _repository.GetByIdAsync(reportId);

            if (report == null)
            {
                return false;
            }

            report.IsResolved = true;
            _repository.Update(report);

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

            report.IsResolved = false;
            _repository.Update(report);

            await _repository.SaveAsync();

            return true;
        }
    }
}
