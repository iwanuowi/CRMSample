package com.example.crm.customer.service

import com.example.crm.app.Constant.CRMConstants
import com.example.crm.customer.model.Customer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository

open class CustomerServiceImpl(private val customerRepository: ICustomerRepository) : CustomerService {
    override fun createCustomer(customer: Customer): Customer {
//        if (customerRepository.findById(customer.id) != null) {
//            "customer already exist"
//        }

        validateCustomer(customer)
        return customerRepository.create(customer)
    }

    override fun updateCustomer(customer: Customer): Customer {
        validateCustomer(customer)
        return customerRepository.update(customer)
    }

    override fun listActiveCustomer(): List<Customer> {
        return customerRepository.findAll().filter { it.status == CustomerStatus.ACTIVE }
    }

    override fun findCustomerById(id: String): Customer? {
       val existingCustomer = customerRepository.findById(id)
        if (existingCustomer == null) {
            throw IllegalArgumentException ("Customer does not exist")
        }
        return existingCustomer
    }

    override fun listCustomers(): List<Customer> {
        return customerRepository.findAll()
    }

    private fun validateCustomer(customer: Customer) {
        require(customer.id.isNotBlank()) { CRMConstants.CUSTOMER_ALREADY_EXISTS }
        require(customerRepository.findById(customer.id) == null) { CRMConstants.CUSTOMER_ALREADY_EXISTS }
        require(customer.name.isNotBlank()) { CRMConstants.CUSTOMER_NAME_CANNOT_BE_BLANK }
        require(customer.phone.isNotBlank()) { CRMConstants.CUSTOMER_PHONE_CANNOT_BE_BLANK }
        require(customer.email.isNotBlank()) { CRMConstants.CUSTOMER_EMAIL_CANNOT_BE_BLANK }
        require(customer.status == CustomerStatus.ACTIVE) { CRMConstants.ONLY_ACTIVE_CUSTOMERS_ALLOWED }
        require(customer.status != null) { CRMConstants.CUSTOMER_STATUS_CANNOT_BE_NULL }
        require(customer.createdAt != null) { CRMConstants.CUSTOMER_CREATED_AT_CANNOT_BE_NULL }
    }
}
