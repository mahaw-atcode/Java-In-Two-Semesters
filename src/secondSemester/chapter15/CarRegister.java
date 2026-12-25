package secondSemester.chapter15;

import java.util.HashSet;
import java.util.Set;

public class CarRegister
{
    private Set<String> permit;
    private Set<String> parked;
    private int capacity;

    public  CarRegister(int capacity){
        if(capacity < 0){
            throw new CarRegisterException("capacity can't be negative ");
        }
        permit = new HashSet<>();
        parked = new HashSet<>();
        this.capacity = capacity;

    }

    public boolean givePermit(String regNum)
    {
        if(permit.contains(regNum))
        {
            System.out.println("car already given permit");
            return false;
        }
        else {
            permit.add(regNum);
            return true;
        }
    }

    public boolean recordParking(String regNum)
    {
//        if(isFull() || !givePermit(regNum))
        if (isFull() || !permit.contains(regNum))
        {
            System.out.println("The car park is full or this car has no permission to park");
            return false;
        }
        else
        {
            parked.add(regNum);
            return true;
        }
    }

    public boolean recordExit(String regNum)
    {
        if(!parked.contains(regNum))
        {
            System.out.println("car is not initially registered");
            return false;
        }
        else
        {
            parked.remove(regNum);
            return true;
        }
    }

    public boolean isParked (String regNum)
    {
        return parked.contains(regNum);
    }

    public boolean isFull()
    {
        return parked.size() == capacity;
    }

    public int numberParked ()
    {
        return parked.size();
    }

    public Set<String> getParked()
    {
        return parked;
    }

    public int  getCapacity()
    {
        return capacity;
    }

//    @Override ////no need for this string class already has its own compare to
//    public String compareTo(Object obj)
//    {
//        return compareTo(parked.hashCode());
//
//    }

}
