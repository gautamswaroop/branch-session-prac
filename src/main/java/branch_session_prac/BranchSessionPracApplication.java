package branch_session_prac;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BranchSessionPracApplication {

	public static void main(String[] args) {

                String name = "Er. Gautam Swaroop";
                System.out.println(name);

		        HashMap<Character, Integer> hm = new HashMap<>();
		for(Character ch: hm.toCharArray()) {
			if(hm.containsKey(ch)) {
				hm.put(ch, hm.get(ch) + 1);
			}
			else {
				hm.put(ch, 1);
			}
		}

		for(Map.entry<Character, Integer> entry: hm.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
                String s = "HashMap works internally using hash table.";
                float y = 5.245;
		SpringApplication.run(BranchSessionPracApplication.class, args);
	}

}
