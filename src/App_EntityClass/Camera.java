package App_EntityClass;

public class Camera {
	
	public int Camera_id;
	public String Brand;
	public String Model;
	public double Price;
	public Camera_Status Status;
	
	public Camera(int camera_id, String brand, String model, double price, Camera_Status status) {
		super();
		Camera_id = camera_id;
		Brand = brand;
		Model = model;
		Price = price;
		this.Status = status;
	}

	public int getCamera_id() {
		return Camera_id;
	}

	public void setCamera_id(int camera_id) {
		Camera_id = camera_id;
	}

	public String getBrand() {
		return Brand;
	}

	public void setBrand(String brand) {
		Brand = brand;
	}

	public String getModel() {
		return Model;
	}

	public void setModel(String model) {
		Model = model;
	}

	public double getPrice() {
		return Price;
	}

	public void setPrice(double price) {
		Price = price;
	}

	public Camera_Status getStatus() {
		return Status;
	}

	public void setStatus(Camera_Status status) {
		Status = status;
	}

	
	
}

