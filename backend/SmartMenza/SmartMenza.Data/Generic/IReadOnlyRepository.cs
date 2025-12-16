using System;
using System.Collections.Generic;
using System.Linq;
using System.Linq.Expressions;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Generic
{
    public interface IReadOnlyRepository<TEntity>
        where TEntity : class
    {
        IQueryable<TEntity> GetAll();

        Task<TEntity> GetByIdAsync(int id);

        Task<TEntity> GetAsync(Expression<Func<TEntity, bool>>
            filter, string? includeProperties = null);
        
        Task<bool> ExistsAsync(Expression<Func<TEntity, bool>> filter);
    }
}