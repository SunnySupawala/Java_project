import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class MapOfInstalment {

    public static void main(String[] args) {
        List<InstalmentAmountOverdueView> list = new ArrayList<InstalmentAmountOverdueView>();
        InstalmentAmountOverdueView instalmentAmountOverdueView1 = new InstalmentAmountOverdueView();
        instalmentAmountOverdueView1.setTotAmountOverdue(new BigDecimal(24));
        instalmentAmountOverdueView1.setCbInvoicingCompany("Sunny");
        InstalmentAmountOverdueView instalmentAmountOverdueView2 = new InstalmentAmountOverdueView();
        instalmentAmountOverdueView2.setTotAmountOverdue(new BigDecimal(25));
        instalmentAmountOverdueView2.setCbInvoicingCompany("Jainesh");

        InstalmentAmountOverdueView instalmentAmountOverdueView3 = new InstalmentAmountOverdueView();
        instalmentAmountOverdueView3.setTotAmountOverdue(new BigDecimal(26));
        instalmentAmountOverdueView3.setCbInvoicingCompany("Hetali");

        list.add(instalmentAmountOverdueView1);
        list.add(instalmentAmountOverdueView2);
        list.add(instalmentAmountOverdueView3);


        Map<BigDecimal, String> collect = list.stream().filter(s -> s.getTotAmountOverdue() != null).collect(toMap(
                value -> value.getTotAmountOverdue(), value -> value.getCbInvoicingCompany()
        ));

        System.out.println(collect);


    }
}
