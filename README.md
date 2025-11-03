# SmartMenza

SmartMenza je studentski projekt razvijan kroz dva kolegija na FOI-u, Analiza i razvoj programa na kojem je fokus na frontend, te u sklopu JCC-a koji organizira Span d.d gdje je fokus stavljen na backend. Aplikacija omogućuje studentima pregled jelovnika, definiranje prehrambenih ciljeva te personalizirane AI preporuke obroka.  
Zaposlenici menze mogu uređivati jelovnik, pratiti povratne informacije i analizirati popularnost jela.  
Projekt se razvija **agilnom metodologijom (Scrum)**.

---

## Tehnologije

U sklopu JCC-a:
- **ASP.NET Web API’s, .NET (uz Swagger kao pomoć u testiranju)**
- **Azure DevOps, Azure Repos**
- **Azure Pipelines (Continuous Integration & Continuous Delivery) i Azure Cloud Services**
- **Azure AI Services**
- **Entity Framework**
- **SQL Server, SQL Server Management Studio (SSMS)**
- **Visual Studio**

U Sklopu AIR-a:
- **Native Android (Kotlin)** 
- **Repozitorij:** Monorepo struktura (backend + frontend)
- **Metodologija:** Scrum (rotirajući Scrum Master svaki sprint)
- ...

---

## 👥 Članovi tima i funkcionalnosti

| Član | Funkcionalnost 1 (Student) | Funkcionalnost 2 (Zaposlenik) | Opis zadataka |
|------|-----------------------------|--------------------------------|----------------|
| **Fran Kundih** | Registracija i prijava (Google/klasična) | Registracija i prijava zaposlenika | Implementira JWT autentifikaciju, Google login, role-based access (student/zaposlenik), API endpointove i Flutter ekrane za login/register. |
| **Emanuel Valec** | Pregled dnevnog menija | Unos i uređivanje menija (CRUD) | Implementira backend za menije (GET, POST, PUT, DELETE), frontend ekrane za pregled menija (student) i uređivanje (zaposlenik). |
| **Filip Podhraški** | Unos vlastitih prehrambenih ciljeva (CRUD) | Nutritivna analiza menija (AI) | Razvija AI module – računa nutritivne vrijednosti jela i povezuje ciljeve s preporukama. |
| **Dominik Černjević** | Ocjenjivanje i komentiranje jela (CRUD) | Pregled osnovne statistike (najpopularnija jela, ocjene) | Razvija sustav za recenzije (CRUD), prikaz ocjena i dashboard sa statistikama. |
| **Domagoj Geri** | Favoriti (CRUD) | ImageGenerator (upload/generiranje slike jela) | Radi Favorite sustav (sprema omiljena jela) i implementira upload/generiranje slika pomoću AI API-ja. |

---

# SmartMenza - Pokretanje projekta

## Preduvjeti
- .NET 8 SDK
- SQL Server LocalDB ili SQL Server

## Inicijalizacija baze podataka

1. **Primijeni migracije i seed podatke:**
```bash
dotnet ef database update --project SmartMenza.Data --startup-project SmartMenza.API
```

Ova komanda će:
- Kreirati bazu podataka `SmartMenza`
- Kreirati sve tablice
- Automatski unijeti test podatke

2. **Pokreni aplikaciju:**
```bash
dotnet run --project SmartMenza.API
```

3. **Otvori Swagger:**
```
https://localhost:5001/swagger
```

## Testni login podaci

**Zaposlenici:**
- Email: `test1@menza.hr`, Password: `test1`
- Email: `test2@menza.hr`, Password: `test2`

**Studenti:**
- Email: `ivo.ivic@student.hr`, Password: `test`
- Email: `petra.tomic@student.hr`, Password: `test`
- Email: `luka.babic@student.hr`, Password: `test`

## Brisanje baze (ako treba resetirati)
```bash
dotnet ef database drop --project SmartMenza.Data --startup-project SmartMenza.API
dotnet ef database update --project SmartMenza.Data --startup-project SmartMenza.API
```
