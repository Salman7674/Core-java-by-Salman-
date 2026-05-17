 package oops;



// class Rectangle
// {
//     private double length;
//     private double breadth;
    
//     public double getLength()
//     {
//         return length;
//     }
    
//     public double getBreadth()
//     {
//         return breadth;
//     }
    
//     public void setLength(double l)
//     {
//         if(l>=0)
//             length=l;
//         else
//             length=0;
//     }
    
//     public void setBreadth(double b)
//     {
//         if(b>=0)
//             breadth=b;
//         else 
//             breadth=0;
//     }
    
//     public double area()
//     {
//         //return length*breadth;
//         return getLength()*getBreadth();
//     }
    
//     public double perimeter()
//     {
//         return 2*(length+breadth);
//     }
    
//     public boolean isSquare()
//     {
//         if(length==breadth)
//             return true;
//         else 
//             return false;
//     }
// }
        

// public class DataHiding{

//     public static void main(String[] args) {
//         Rectangle r=new Rectangle();
//         r.setLength(10.5);//check with negative values.
//         r.setBreadth(5.5);
        
//         System.out.println("Area "+r.area());
//         System.out.println("Perimeter "+r.perimeter());
//         System.out.println("Is Square "+r.isSquare());
        
//         System.out.println("Length "+r.getLength());
//         System.out.println("Breadth "+r.getBreadth());
//     }
    
// }


class Product
{
    private String itemNo;
    private String name;
    private double price;
    private short qty;
    
    public Product(String itemno)
    {
        itemNo=itemno;
    }
    public Product(String itemno,String name)
    {
        itemNo=itemno;
        this.name=name;
    }
    public Product(String itemno,String name,double price,short qty)
    {
        itemNo=itemno;
        this.name=name;
        setPrice(price);
        setQuantity(qty);
    }
    //getter
    public String getItemNo(){return  itemNo;}
    public String getName(){return name;}
    public double getPrice(){return price;}
    public short getQuantity(){return qty;}
    ///setter
    public void setPrice(double price)
    {
        this.price=price;
    }
    public void setQuantity(short qty)
    {
        this.qty=qty;
    }
}

class Customer
{
    private String custId;
    private String name;
    private String address;
    private String phno;
    //constructors
    public Customer(String custId,String name)
    {
        this.custId=custId;
        this.address=name;
    }
    public Customer(String custId,String name,String address,String phno)
    {
        this.custId=custId;
        this.address=name;
        setAddress(address);
        setPhno(phno);
    }
    
    public String getCustId(){return custId;}
    public String getName(){return name;}
    public String getAddress(){return address;}
    public String getPhno(){return phno;}
    
    public void setAddress(String address)
    {
        this.address=address;
    }
    public void setPhno(String phno)
    {
        this.phno=phno;
    }
}

public class DataHiding
{
    public static void main(String[] args) 
    {
        
    }   
}