/**
 * 
 */
package test2you;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * @author Sai Nitish Kumar Reddy Maddela
 * @version January 10, 2023
 *
 */
public class CTKDSUtils {
	/**
	 * This utility method will read data from customer.csv file and stores each
	 * line as a customer object and returns a List<Customer>
	 * 
	 */
	public static List<Customer> customerOrders() {
		String file_1 = "src/CS4330_cwkData/customerOrders.csv";
		BufferedReader br1 = null;
		String currentRow = "";
		int lineNumber = 0;
		List<Customer> customerRequests = new LinkedList<>();
		try {
			br1 = new BufferedReader(new FileReader(file_1));
			while ((currentRow = br1.readLine()) != null) {
				String[] orders = currentRow.split(",");
				
				/**
				 * This condition is to check if whether the line is header or not.
				 * 
				 */
				if (lineNumber == 0) {
					lineNumber += 1;
				}
				
				/**
				 * This condition is to process the data other than the header.
				 */
				else if (lineNumber >= 1) {
					String priority = orders[1];
					Customer customer = new Customer();
					customer.setOrderOfInput(Integer.parseInt(orders[0]));
					customer.setPriority(priority);
					customer.setName(orders[2]);
					customer.setQuantity(Integer.parseInt(orders[3]));
					customer.setLocation(orders[4]);
					
					/**
					 * setPriorityOrder is used to set the Priority of the order or requests(0, 1, or 2) 
					 * Keyworker--> 0, Symptomatic --> 1, and  Standard --> 2
					 * 
					 */
					customer.setPriorityOrder(
							priority.equals("Keyworker") ? 0 : (priority.equals("Symptomatic")) ? 1 : 2);
					
					/**
					 * Adding Customer object to the List. 
					 */
					customerRequests.add(customer);
				}
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return customerRequests;
	}

	/**
	 * This utility method takes List<Customer> data as input and sorts the data
	 * according to the compareTo method overriden in the Customer class. And
	 * returns the sorted data of List<Customer>.
	 */
	public static List<Customer> sortData(List<Customer> data) {
		Collections.sort(data);
		return data;
	}

	/**
	 * This utility method reads the data from warehouseStock.csv file and 
	 * returns the Map<String, Integer> where Warehouse name as String key and stock
	 * available as Integer value.
	 */
	public static Map<String, Integer> warehouseStock() {
		String file = "src/CS4330_cwkData/warehouseStock.csv";
		BufferedReader br = null;
		String currentLine = "";
		Map<String, Integer> stockAvailableAtWarehouse = new HashMap<>();
		int lineNumber = 0;
		try {
			br = new BufferedReader(new FileReader(file));

			while ((currentLine = br.readLine()) != null) {
				String[] warehouseData = currentLine.split(",");
				
				/**
				 * This condition is to check if whether the line is header or not.
				 */
				if (lineNumber == 0) {
					lineNumber += 1;
				}
				
				/**
				 * This condition is to process the data other than the header.
				 */
				else if(lineNumber >= 1) {
					String warehouseName = warehouseData[0];
					Integer stock = Integer.parseInt(warehouseData[1]);
					
					/**
					 * Adding Warehouse name as key, Stock as value to the Map.
					 */
					stockAvailableAtWarehouse.put(warehouseName, stock);
				}
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File not found!!!!!");
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// TODO Auto-generated method stub
		return stockAvailableAtWarehouse;
	}
	
	/**
	 * Creating Map object with warehouse name as key and value as Map<String, Integer> with warehouse name as key and distance as value.
	 * Example:  {Test2You={A=10, C=31, D=30, E=5}, A={Test2You=10, C=10, D=12, E=13},....}
	 */
	public static Map<String, Map<String, Integer>> warehouseLocationPointsData(){
        Map<String, Integer> warehouseStockData = warehouseStock();
        
		/**
		 *  Adding all the warehouse names into the List. 
		 */
        LinkedList<String> warehouseNames = new LinkedList<>(warehouseStockData.keySet());
		
        /**
		 *  Adding starting point i.e., Test2you to the list at the First location. 
		 */
        warehouseNames.addFirst("Test2You");
        String file = "src/CS4330_cwkData/warehouseLocationMap.csv";
        BufferedReader br = null;
        String currentLine = "";
        Map<String,Map<String,Integer>> currentWarehouse = new LinkedHashMap<>();
        int lineNumber = 0;
        try {
            br = new BufferedReader(new FileReader(file)); 

            while((currentLine = br.readLine())!= null) {
                String [] warehouseData = currentLine.split(",");

                if(lineNumber>=1) {
                    Map<String,Integer> locationOfAllWarehouses = new LinkedHashMap<>();
                    String warehouseName = warehouseData[0];
           
                    for(int index = 1; index < warehouseData.length; index++) {
						
                    	/**
						 * Checks whether the current wareouse location and next visting loaction is not same.
						 */
                    	if(!warehouseNames.get(index-1).equals(warehouseName)){
							
                    		/**
							 * Adding warehouse data to the Visting warehouse data only if the stock is
							 * availble at the warehouse.
							 */
                            if(warehouseStockData.getOrDefault(warehouseNames.get(index - 1),2) > 0) {
                                locationOfAllWarehouses.put(warehouseNames.get(index - 1), Integer.parseInt(warehouseData[index]));
                            }
                        }
                    }
                    
                    /**
					 * Adding warehouse data to the visting warehouse data only if the stock is availble at the warehouse.
					 */
                    if(warehouseStockData.getOrDefault(warehouseName,2)>0 ) {
                        currentWarehouse.put(warehouseName, locationOfAllWarehouses);
                    }
                }
                if(lineNumber==0) {
                    lineNumber +=1;
                }

            }
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        //System.out.println(currentWarehouse);
        return currentWarehouse;
    }

   
}
