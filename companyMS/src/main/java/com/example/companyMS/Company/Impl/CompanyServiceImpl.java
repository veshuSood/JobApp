package com.example.companyMS.Company.Impl;



import com.example.companyMS.Company.Company;
import com.example.companyMS.Company.CompanyRepository;
import com.example.companyMS.Company.CompanyService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public Boolean updateCompany(Company updatedCompany, Long id) {
        Optional<Company> companyOptional=companyRepository.findById(id);
        if(companyOptional.isPresent()){
            Company c=companyOptional.get();
            c.setName(updatedCompany.getName());
            c.setDescription(updatedCompany.getDescription());

            companyRepository.save(c);
            return true;
        }
        return false;
    }

    @Override
    public void createCompany(Company company) {
        companyRepository.save(company);
    }

    @Override
    public boolean deleteCompany(Long id) {
       if(companyRepository.existsById(id)) {
           companyRepository.deleteById(id);
           return true;
       }
       return false;
    }

    @Override
    public Company getComapanyById(Long id) {
        return companyRepository.findById(id).orElse(null);

    }


}
