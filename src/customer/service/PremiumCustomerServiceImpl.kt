package com.example.crm.customer.service

import com.example.crm.app.Constant.CRMConstants
import com.example.crm.customer.model.Customer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository

open class PremiumCustomerServiceImpl(private val customerRepository: ICustomerRepository) : CustomerServiceImpl(customerRepository) {
    override fun createCustomer(customer: Customer): Customer {
        if (!customer.isPremium) {
            throw IllegalArgumentException("Customer is no premium")
        }
        return super.createCustomer(customer)
    }

    override fun updateCustomer(customer: Customer): Customer {
        return super.updateCustomer(customer)
    }

    override fun listActiveCustomer(): List<Customer> {
        return super.listActiveCustomer()
    }

    override fun findCustomerById(id: String): Customer? {
        return super.findCustomerById(id)
    }

    override fun listCustomers(): List<Customer> {
        return super.listCustomers()

    }
}
