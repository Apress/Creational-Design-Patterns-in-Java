package appa.demo1.creator;

import factory.vehicles.Vehicle;

public abstract class VehicleFactory
{
    public Vehicle createAndValidateVehicle(String type)
    {
        Vehicle vehicle= createVehicle(type);
        vehicle.validate();
        return vehicle;
    }

   // This is the "factory method".
    protected abstract Vehicle createVehicle(String type);
}   
