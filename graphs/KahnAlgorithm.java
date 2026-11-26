public class KahnAlgorithm{
public static ArrayList<Integer> topoSort(List<List<Integer>> list){
int n = list.size();
int indegree[] = new indegree[n];
Queue<Integer> q = new LinkedList<>();
ArrayList<Integer> result = new ArrayList<>();
// find the indegree of each
for(int i= 0; i<n; i++){
for(int j : list.get(i)){
indegree[j]++;
}
}
// add all nodes having indegree is 0
for(int i = 0; i<n; i++){
if(indegree[i] == 0){
q.add(i);
}
}

// kahn's algo
while(!q.isEmpty()){
int top = q.poll();
result.add(top);
for(int next : list.get(top)){
indegree[next]--;
if(indegree[next] == 0){
q.add(next);
}
}
}
return result;
}
}
