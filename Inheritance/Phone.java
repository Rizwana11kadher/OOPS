class Phone
{
    private String brand;

    Phone(String brand)
    {
        this.brand =  brand;
    }

    public String getBrand()
    {
        return brand;
    }
    public void call()
    {
        System.out.println("Calling "+ brand + " phone ");
    }
}

class SmartPhone extends Phone
{
    private String os;

    SmartPhone(String os, String brand)
    { super(brand);
      this.os=os;
    }

    public String getOS()
    {
        return os;
    }

    public void  browse()
    {
        System.out.println("Browsing in "+ getBrand() + " mobile which has " + os + " processor" );
    }
}

class PhoneObj
{
    public static void main(String[]args)
    {
    SmartPhone ref = new SmartPhone("windows", "moto");
    ref.call();
    ref.browse();
    }
    
}