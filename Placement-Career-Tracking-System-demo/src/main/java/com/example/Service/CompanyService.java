package com.example.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Model.Company;
import com.example.Repository.CompanyRepository;

// import java.util.List;

// import org.apache.el.stream.Optional;
// import org.springframework.stereotype.Service;

// import com.example.Model.Company;
// import com.example.Repository.CompanyRepository;

// @Service
// public class CompanyService {

//     private final CompanyRepository companyRepository;

//     public CompanyService(CompanyRepository companyRepository){
//         this.companyRepository = companyRepository;
//     }

//     public Company saveCompany(Company company){
//         return companyRepository.save(company);
//     }

//     public List<Company> getAllCompanies(){
//         return companyRepository.findAll();
//     }

//     public void deleteCompany(Long id){
//         companyRepository.deleteById(id);
//     }
// }
// public List<company> getallcompany(){
//     return companyRepository.findAll();

// }
//     //get company id

//     public Company getCompanyById(Long id) {
//         Optional<Company> company = companyRepository.findById(id);
//         return company.orElseThrow(() ->
//                 new RuntimeException("Company not found with id " + id));
//     }


//     //deleted company

//     public void deleteCompanyService(Long id) {
//         companyRepository.deleteById(id);
//     }


@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository){
        this.companyRepository = companyRepository;
    }

    public Company saveCompany(Company company){
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies(){
        return companyRepository.findAll();
    }

    public Company getCompanyById(Long id){
        return companyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Company not found"));
    }

    public void deleteCompany(Long id){
        companyRepository.deleteById(id);
    }
}