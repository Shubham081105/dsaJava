//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Box n=new Box();
    List<Integer> l1=List.of(1,2,3,4);
    System.out.println(n.max(l1));
    n.printElement(l1);
    List<Employee> employeeList=new ArrayList<>();
    employeeList.add(new Employee(24,"Shubham",10000));
    employeeList.add(new Employee(24,"Sahil",12000));
    employeeList.add(new Employee(25,"Sidhant",13000));
//    System.out.println("Before Sort"+employeeList);
//    Collections.sort(employeeList);
//    System.out.println("After Sort"+employeeList);
    System.out.println("Before Sort"+employeeList);
    employeeList.sort(Comparator.comparingInt((Employee e)->e.getAge())
            .thenComparing(Comparator.comparingInt((Employee::getSalary)).reversed())
    );
    System.out.println("After Sort"+employeeList);
}
