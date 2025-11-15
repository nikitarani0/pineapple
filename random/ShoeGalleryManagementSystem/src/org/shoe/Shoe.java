package org.shoe;

import java.io.Serializable;

public class Shoe implements Serializable, Comparable<Shoe>
{
	private static final long serialVersionUID = 1L;
	private static int shoeCounter=0;
	private int shoeId;
	private String name;
	private String brand;
	private int scale;
	private double price;
	private boolean availableInGallery;
	private ShoeType shoeType;
	
	//default constructor
		public Shoe()
		{
			// TODO Auto-generated constructor stub
		}
	
	//parameterized constructor
	public Shoe(String name, String brand, int scale,double price, boolean availableInGallery, ShoeType shoeType) throws ShoeException{
		super();
		this.shoeId = ++shoeCounter;
		this.name = name;
		this.brand = brand;
		this.scale = scale;
		this.price=price;
		this.availableInGallery = availableInGallery;
		this.shoeType = shoeType;
	}

	//getters
	public int getShoeId() {
		return shoeId;
	}

	public String getName() {
		return name;
	}

	public String getBrand() {
		return brand;
	}

	public int getScale() {
		return scale;
	}
	
	public double getPrice() {
		return price;
	}

	public boolean isAvailableInGallery() {
		return availableInGallery;
	}

	public ShoeType getShoeType() {
		return shoeType;
	}

	//setters
	
	public void setName(String name) throws ShoeException {
	    validateName(name);
	    this.name = name;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public void setScale(int scale) throws ShoeException {
	    validateScale(scale);
	    this.scale = scale;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}

	public void setAvailableInGallery(boolean availableInGallery) {
		this.availableInGallery = availableInGallery;
	}
	
	public void setShoeType(ShoeType shoeType) throws ShoeException {
	    validateShoeType(shoeType);
	    this.shoeType = shoeType;
	}
	
	//helpermethods/validations
	private void validateScale(int scale) throws ShoeException
	{
		if(scale>10||scale<1)
			throw new ShoeException("Invalid scale, scale should be between 1 and 10");
	}
	
	private void validateName(String name) throws ShoeException
	{
		if(name.length()<3||name.length()>20)
			throw new ShoeException("Length should be between 3 and 20");
	}
	
	private void validateShoeType(ShoeType shoeType) throws ShoeException
	{
		if(shoeType==null)
			throw new ShoeException("Invalid shoe type");
	}

	@Override
	public String toString() {
		return "Shoe [shoeId=" + shoeId + ", name=" + name + ", brand=" + brand + ", scale=" + scale
				+ ", price="+ price+", availableInGallery=" + availableInGallery + ", shoeType=" + shoeType + "]";
	}

	@Override
	public int compareTo(Shoe o) {
		// TODO Auto-generated method stub
		return Integer.compare(this.shoeId, o.shoeId );
	}
	
	
}
