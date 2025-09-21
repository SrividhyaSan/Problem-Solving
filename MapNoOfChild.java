package StudyOpedia;
import java.util.*;
public class MapNoOfChild {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		LinkedHashMap<String, ArrayList<String>> r = new LinkedHashMap<>();
		r.put("shaw", new ArrayList<>(Arrays.asList("luke")));
		r.put("rooney", new ArrayList<>(Arrays.asList("wayne", "ram")));
		r.put("ronaldo", new ArrayList<>(Arrays.asList("rooney", "shaw")));
		for (String p : r.keySet()) {
			System.out.println(p + " " + r.get(p));
		}
		int ct = 0;
		String p = sc.nextLine();
		if(r.containsKey(p)){

			for (String c : r.get(p)) {
				if (r.containsKey(c)) {
					for (String gc : r.get(c)) {
						ct++;
					}
				}
				else ct++;
			}
		}
		System.out.println(ct);
//     while(sc.hasNextLine()){
//         ArrayList<String> al=new ArrayList<>();
//         String k=sc.nextLine();
//         if(k.equals("exit")){
//             break;
//         }
//         while(sc.hasNextLine()){
//            String v=sc.nextLine();
//            if(v.equals("done")){
//                break;
//            }
//            else{
//                al.add(v);
//            }
//         }
//         r.put(k,al);
//     }



//		 String[][] relationships = {
//		            {"luke", "shaw"},
//		            {"wayne", "rooney"},
//		            {"rooney", "ronaldo"},
//		            {"shaw", "rooney"}
//		        };
//		        // Convert the relationships into a Map
//		        Map<String, List<String>> parentToChildrenMap = new HashMap<>();
//		        for (String[] relation : relationships) {
//		            String child = relation[0];
//		            String parent = relation[1];
//
//		            // Add child to the parent's list of children
//		            parentToChildrenMap.computeIfAbsent(parent, k -> new ArrayList<>()).add(child);
//		        }
//
//		        // Given person to find grandchildren for
//		        String person = "ronaldo";
//		        int grandchildCount = findGrandchildrenCount(parentToChildrenMap, person);
//		        
//		        // Output the result
//		        System.out.println("Number of grandchildren for " + person + ": " + grandchildCount);
//		    }
//
//		    // Method to find the number of grandchildren
//		    private static int findGrandchildrenCount(Map<String, List<String>> map, String person) {
//		        // Get the children of the given person
//		        List<String> children = map.get(person);
//		        if (children == null) {
//		            return 0; // No children, thus no grandchildren
//		        }
//
//		        // Count the grandchildren
//		        int grandchildCount = 0;
//		        for (String child : children) {s
//		            List<String> grandchildren = map.get(child);
//		            if (grandchildren != null) {
//		                grandchildCount += grandchildren.size();
//		            }
//		        }
//		        
//		        return grandchildCount;
	}
}