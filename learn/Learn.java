import java.util.*;
import java.util.stream.*;
class Learn{
	public static void main(String[] args){
		List<Integer> nums=List.of(30,60,40,50);
		int result=nums.stream().filter(n->n>35)
		.map(n->n*2).mapToInt(n->n).sum();
		System.out.println(result);
	}
}