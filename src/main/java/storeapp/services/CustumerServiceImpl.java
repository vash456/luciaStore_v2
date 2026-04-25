package storeapp.services;

import storeapp.domain.Customer;
import storeapp.repository.CustomerRepository;
import storeapp.utils.CustomerFormValidation;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CustumerServiceImpl implements CustumerService {

    Scanner sc = new Scanner(System.in);

    //Ahora vamos a comunicar las clases , para eso vamos a crear una instancia de la capa inmediatamente anterior
    private final CustomerRepository customerRepository;

    public CustumerServiceImpl( CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;

    }
    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAllCustomers();
    }

    @Override
    public boolean existsById(int id) {
        return customerRepository.existsById(id);
    }

    @Override
    public Customer createCustomer() {

        Customer customer = new Customer();

        int id;
        while (true) {
            id = CustomerFormValidation.validateInt("Ingrese el id del cliente");
            if (customerRepository.existsById(id)) {
                System.out.println("Error: ya existe un cliente con ese id, intente con otro");
            } else {
                break;
            }
        }
        customer.setId(id);

        customer.setName(CustomerFormValidation.validateString("Ingrese el nombre del cliente"));
        customer.setLastName(CustomerFormValidation.validateString("Ingrese el apellido del cliente"));
        customer.setEmail(CustomerFormValidation.validateString("Ingrese el email del cliente"));
        customer.setPassword(CustomerFormValidation.validateString("Ingrese el password del cliente"));
        customer.setStatus(CustomerFormValidation.validateBoolean("Estado del cliente (true = activo / false = inactivo)"));
        customer.setQuote(CustomerFormValidation.validatePositiveDouble("Ingrese el cupo del cliente"));
        customer.setCustomerType(CustomerFormValidation.validateString("Ingrese el tipo de cliente"));

        System.out.println("Cliente creado de forma exitosa");

        return customerRepository.saveCustomer(customer);
    }

    @Override
    public Customer getCustomerById(int id) {

        return customerRepository.findCustomerById(id);
    }

    @Override
    public Optional<Customer> getCustomerByEmail(String email) {
        return Optional.empty();
    }


    @Override
    public Customer updateCustomer(int id) {

        System.out.println("Estoy en el service");
        Customer customer = customerRepository.findCustomerById(id);

        if(customer.getId() == id){

            System.out.println("Actualizar 1. id 2. Nombre 3 Apellido 4.Correo 5. Contraseña");
            int option = CustomerFormValidation.validateInt("Opcion");

            switch (option){
                case 1:
                    customer.setId(CustomerFormValidation.validateInt("Actualizar id"));
                    break;
                case 2:
                    customer.setName(CustomerFormValidation.validateString("Actualzar nombre"));
                    break;
                case 3:
                    customer.setLastName(CustomerFormValidation.validateString("Actualizar Apellido"));
                    break;
                case 4:
                    customer.setEmail(CustomerFormValidation.validateString("Actualizar Email"));
                    break;
                case 5:
                    customer.setPassword(CustomerFormValidation.validateString("Actualizar contraseña"));
                default:
                    System.out.println("Seleccione una opcion");
                    break;
            }

            customerRepository.updateCustomer(id);
        }else{
            System.out.println("Cliente  no encontrado");
        }



        return customer;
    }

    @Override
    public void deleteCustomer(int id) {

        customerRepository.deleteCustomer(id);

    }
}
