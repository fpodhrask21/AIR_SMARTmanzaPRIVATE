using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.User;
using SmartMenza.Data.Generic;
using SmartMenza.Data.Entities;
using Entities = SmartMenza.Data.Entities;

namespace SmartMenza.Business.Services.UserData
{
    public class UserDataService : IUserDataService
    {
        private readonly IRepository<Entities.UserData> _repo;
        private readonly IRepository<Entities.User> _userRepo;
        private readonly IMapper _mapper;

        public UserDataService(
            IRepository<Entities.UserData> repo,
            IRepository<Entities.User> userRepo,
            IMapper mapper)
        {
            _repo = repo;
            _userRepo = userRepo;
            _mapper = mapper;
        }

        public async Task<UserDataDto?> GetAsync(int userId)
        {
            var entity = await _repo.GetAll().FirstOrDefaultAsync(x => x.UserId == userId);
            return entity == null ? null : _mapper.Map<UserDataDto>(entity);
        }

        public async Task<UserDataDto> UpsertAsync(int userId, UserDataUpsertDto dto)
        {
            var userExists = await _userRepo.GetAll().AnyAsync(u => u.Id == userId);
            if (!userExists) throw new KeyNotFoundException("User not found.");

            var existing = await _repo.GetAll().FirstOrDefaultAsync(x => x.UserId == userId);

            if (existing == null)
            {
                var created = _mapper.Map<Entities.UserData>(dto);
                created.UserId = userId;
                _repo.Add(created);
                await _repo.SaveAsync();
                return _mapper.Map<UserDataDto>(created);
            }

            existing.Height = dto.Height;
            existing.Weight = dto.Weight;
            existing.Age = dto.Age;
            existing.WeightGoal = dto.WeightGoal;
            existing.ActivityLevel = dto.ActivityLevel;
            existing.Sex = dto.Sex;
            _repo.Update(existing);
            await _repo.SaveAsync();

            return _mapper.Map<UserDataDto>(existing);
        }
    }
}