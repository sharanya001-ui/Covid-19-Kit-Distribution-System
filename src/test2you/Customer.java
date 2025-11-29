/**
 * 
 */
package test2you;

/**
 * @author Sai Nitish Kumar Reddy Maddela
 * @version January 10, 2023
 */
public class Customer implements Comparable<Customer>{
	
	private int orderOfInput;
	private String priority ;
	private String name;
	private int quantity;
	private String location;
	/**
	 * This field is used to give some priority order based on Priority
	 * Keyworker --> 0
	 * Symptomatic --> 1
	 * Standard --> 2
	 */
	private int priorityOrder;
	private int fulfilledNumber;
	/**
	 * @return the orderOfInput
	 */
	public int getOrderOfInput() {
		return orderOfInput;
	}
	/**
	 * @param orderOfInput the orderOfInput to set
	 */
	public void setOrderOfInput(int orderOfInput) {
		this.orderOfInput = orderOfInput;
	}
	/**
	 * @return the priority
	 */
	public String getPriority() {
		return priority;
	}
	/**
	 * @param priority the priority to set
	 */
	public void setPriority(String priority) {
		this.priority = priority;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the quantity
	 */
	public int getQuantity() {
		return quantity;
	}
	/**
	 * @param quantity the quantity to set
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	/**
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}
	/**
	 * @param location the location to set
	 */
	public void setLocation(String location) {
		this.location = location;
	}
	/**
	 * @return the priorityOrder
	 */
	public int getPriorityOrder() {
		return priorityOrder;
	}
	/**
	 * @param priorityOrder the priorityOrder to set
	 */
	public void setPriorityOrder(int priorityOrder) {
		this.priorityOrder = priorityOrder;
	}
	
	/**
	 * @return the fulfilledNumber
	 */
	public int getFulfilledNumber() {
		return fulfilledNumber;
	}
	/**
	 * @param fulfilledNumber the fulfilledNumber to set
	 */
	public void setFulfilledNumber(int fulfilledNumber) {
		this.fulfilledNumber = fulfilledNumber;
	}
	@Override
	public String toString() {
		return String.format("Order of Input %-3d, %-15s, %-25s, %-3d , %-3d, %s \n",orderOfInput,priority,name,quantity,fulfilledNumber,location);
	}
	
	@Override
	public int compareTo(Customer c1) {
		/**
		 * Returns positive integer if current object priorityOrder is greater than newly added object.
		 * Returns negative integer if current object priorityOrder is less than newly added object.
		 * Returns zero if current object priorityOrder and newly added object priorityOrder is same..
		 */
		return this.getPriorityOrder() - c1.getPriorityOrder();
	}
}
