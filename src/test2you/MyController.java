/**
 * 
 */
package test2you;

import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * @author Sai Nitish Kumar Reddy Maddela
 * @version January 10, 2023
 */
public class MyController implements Controller {
	
	/**
	 * Assigning Warehouse stock details to the Map by calling warehouseStock() utility method.
	 */
	private Map<String,Integer> warehouseData = CTKDSUtils.warehouseStock();
	
	/**
	 * Assigning customerOrders to the List by calling customerOrders() utility method.
	 */
	private List<Customer> customerOrdersList = CTKDSUtils.customerOrders();
	
	/**
	 * Creating a new List<Customer> to add the fulfilled orders.
	 */
	List<Customer> fulFilledRequests = new LinkedList<>();
	
	/**
	 * Creating a new List<Customer> to add the partially fulfilled and unfulfilled orders.
	 */
	List<Customer> unfulFilledRequests = new LinkedList<>();
	private List<WareHousePath> shortestPathList = new LinkedList<>();
	
	private int totalStockAvailable = 0;
	
	@Override
	public String listAllRequests() {
		
		/**
		 * Creating a copy of CustomerOrdersLists by sorting.
		 */
		List<Customer> listOfCustomerRequests = CTKDSUtils.sortData(this.customerOrdersList);
		String orderListString = "";
		
		/**
		 * Looping sorted customer requests to concatinate to return as String.
		 */
        for(Customer customer : listOfCustomerRequests){
            orderListString += customer.toString();
        }
        System.out.println("Order of Input    , Priority    , Name   , Ordered No.    ,Fulfilled No.    , Address \n");
		return orderListString;
	}

	@Override
	public String listFulfilledRequests() {
		// TODO Auto-generated method stub
		
		for(Entry<String, Integer> warehouseEntry: this.warehouseData.entrySet()) {
			if(warehouseEntry.getValue()>0) {
				this.totalStockAvailable += warehouseEntry.getValue();
			}
		}
		/**
		 * Creating a queue by using sorted customer requests. 
		 */
		Queue<Customer> queue = new ArrayDeque<>(CTKDSUtils.sortData(this.customerOrdersList));
		
		/**
		 * Looping until the queue is empty. 
		 */
		while(queue.size()>0) {
			
			Customer customer = queue.peek(); // Retriving the head of the queue without removing it.
			if(this.totalStockAvailable >= customer.getQuantity()) { // checks if taotal available stock is enough to fulfill the customer order.
				this.totalStockAvailable -= customer.getQuantity(); // if above condition is true, deducting the total stock by the quantity required by the customer(customer.getQuantity()).
				customer.setFulfilledNumber(customer.getQuantity()); // Updating the fulfilled No for the customer.
				this.fulFilledRequests.add(queue.poll()); // Adding customer to the fulfilledRequest List and removing the head from the queue.
				
			}
			else if((customer.getQuantity()>this.totalStockAvailable)) { // checks if taotal available stock is less to fulfill the customer order.
				customer.setFulfilledNumber(this.totalStockAvailable); // Updating the fulfilled No for the customer.
				this.totalStockAvailable = 0; // Updating the total stock available to empty.
				this.unfulFilledRequests.add(queue.poll()); // Adding customer to the unfulfilledRequest List and removing the head from the queue.
			}
			else { // condition to add unfulFilledRequests to the list
				this.unfulFilledRequests.add(queue.poll()); // Adding customer to the unfulfilledRequest List and removing the head from the queue.
			}
		}

		String fulFilledRequestsString = "";
        for(Customer customer : this.fulFilledRequests){
        	fulFilledRequestsString += customer.toString(); // Concatinating the fulFilledRequest to String by using for loop.
        }

		return fulFilledRequestsString;
	}

	@Override
	public String listPushedRequests() {
		
		// TODO Auto-generated method stub
		String unfulFilledRequestsString = "";

        for(Customer customer : this.unfulFilledRequests){ 
        	unfulFilledRequestsString += customer.toString(); // Concatinating the unfulFilledRequest to String by using for loop.
        }
		return unfulFilledRequestsString;
	}

	@Override
	public String listAvailableWarehouses() {
		
		
		String warehouseDataInString = "";
		System.out.println("Warehouse, Stock");
		for(Entry<String, Integer> warehouseEntry: this.warehouseData.entrySet()) {
			if(warehouseEntry.getValue()>0) { // Checks if stock is available or stock is greater than 0. 
				warehouseDataInString += String.format("%-5s %-5d\n",warehouseEntry.getKey(),warehouseEntry.getValue());
			}
		}
		return warehouseDataInString;
	}

	@Override
	public String showShortestPathWithStock() {
		
		// TODO Auto-generated method stub
		return getShortestPath(CTKDSUtils.warehouseLocationPointsData());
	}
	public String getShortestPath(Map<String, Map<String, Integer>> warehouseLocationMapData){
        Map<String,Object> visitedWarehouses = new LinkedHashMap<>();
        visitedWarehouses.put("path","");
        visitedWarehouses.put("distance",0);
        visitedWarehouses.put("next","");
        visitedWarehouses.put("prev","Test2You");
        int start = 0;
        for(Map.Entry<String,Map<String, Integer>> data : warehouseLocationMapData.entrySet()){
            if(warehouseLocationMapData.keySet().size()-1 > start) {
                visitedWarehouses = getNextNearestMapData(visitedWarehouses.get("next").equals("") ?
                        data.getValue() : warehouseLocationMapData.get(visitedWarehouses.get("next")), visitedWarehouses);
                start+=1;
            }
        }

        String path = visitedWarehouses.get("path").toString();
        Map<String, Integer> returnJourney = warehouseLocationMapData.get(""+path.charAt(path.length()-1));
        WareHousePath wareHousePath = new WareHousePath(""+path.charAt(path.length()-1),"Test2You",returnJourney.get("Test2You"));
        this.shortestPathList.add(wareHousePath);
        String shortestPathString = "";
        int shortestDistancePath = 0;
        for(int i=0 ;i<shortestPathList.size();i++){
            WareHousePath wareHousesTraveled=shortestPathList.get(i);
            shortestDistancePath += wareHousesTraveled.getDistanceCoverd();
            if(i==0){
                shortestPathString += wareHousesTraveled.getFrom() + " -> (" +  wareHousesTraveled.getDistanceCoverd() + ") -> " + wareHousesTraveled.getTo();
            }
            else{
                shortestPathString += " -> (" +  wareHousesTraveled.getDistanceCoverd() + ") -> " + wareHousesTraveled.getTo();
            }
        }
        System.out.println("Distance covered " + shortestDistancePath);
        return shortestPathString;
    }
	
	/**
	 * Returns a Map object containing the path refering the locations covered so far, 
	 * next referring to which nearest warehouse to be visited from the current warehouse loaction. 
	 */

    public Map<String,Object > getNextNearestMapData( Map<String, Integer> map, Map<String,Object> visitedWarehouses){
		
    	/**
		 * Prioritising the warehouses to the queue according to nearest warehouse to be processed next.
		 */
        PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>((a,b) -> a.getValue()-b.getValue());
		
        /**
		 * Adding all warehouses distance from the current warehouse loaction to the
		 * queue.
		 */
        map.entrySet().stream().forEach(stringIntegerEntry -> pq.add(stringIntegerEntry));
		
        /**
		 * Looping until we get the nearest warehouse from the current warehouse
		 * location.
		 */ 
        while (true){ 
            Map.Entry<String, Integer> warehouseEntry = pq.peek();
			/** 
			 * Checks condition whether we have visited the warehouse earlier or not.
			 * If visited, we are removing the warehouse with shortest distance that is available in the Priority queue as head or first element.  
			 */
            if(visitedWarehouses.get("path").toString().contains(warehouseEntry.getKey())){
                pq.poll();
            }
            
            /** 
			 * Checks condition nearest warehouse is at starting point or not.
			 * If true, we are removing the warehouse data that is available in the Priority queue as head or first element.  
			 */
            else if(visitedWarehouses.get("prev").toString().equals(warehouseEntry.getKey())){
                pq.poll();
            }
            
			/**
			 * Updating the Map with the warehouse name to be visited next. Creating a
			 * object of warehouse path and adding it the List<WareHousePath> which is
			 * currently visited.
			 */
            else{
                WareHousePath wareHousePath = new WareHousePath(visitedWarehouses.get("next").toString().equals("") ? "Test2You" : shortestPathList.get(shortestPathList.size()-1).getTo(),warehouseEntry.getKey(),warehouseEntry.getValue());
                this.shortestPathList.add(wareHousePath);
                visitedWarehouses.put("path",visitedWarehouses.get("path")+warehouseEntry.getKey());
                visitedWarehouses.put("next",warehouseEntry.getKey());
                visitedWarehouses.put("distance",(int)visitedWarehouses.get("distance")+warehouseEntry.getValue());
                pq.poll();
                break;
            }
        }
        return visitedWarehouses;
    }
}
