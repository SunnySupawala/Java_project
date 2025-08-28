package com.crif.query;

import java.math.BigDecimal;

public class XmlGenerator {

    public static void main(String[] args) {
        int numberOfEntries = 1076; // Define how many entries you want to generate
        StringBuilder xmlBuilder = new StringBuilder();
        
        // XML root and structure start
        //xmlBuilder.append("<roleCP cbCustomerProductRole=\"01\">\n");

        for (int i = 1; i <= numberOfEntries; i++) {
            String contractId = String.format("SS_06_12_2024_A1_%d", i); // Incremented contractId
            String installmentNumber = String.format("TB_RH_%d", i);
            String externalId = String.format("SS_06_12_2024_A1-1-%d", i);
            xmlBuilder.append("<roleCP cbCustomerProductRole=\"01\">\n");
            xmlBuilder.append("    <creditProduct>\n")
                      .append("        <cbProductType>09</cbProductType>\n")
                      .append("        <cbDelinquent>Y</cbDelinquent>\n")
                      .append("        <contractId>").append(contractId).append("</contractId>\n")
                      .append("        <operationStartDate>2011-04-29</operationStartDate>\n")
                      .append("        <amountCreditLimit>").append(new BigDecimal(7000 + i * 100)).append("</amountCreditLimit>\n")
                      .append("        <cbCurrency>EUR</cbCurrency>\n")
                      .append("        <cbDirectDebtYN>Y</cbDirectDebtYN>\n")
                      .append("        <cbPaymentMethod>RI</cbPaymentMethod>\n")
                      .append("        <nrOfInstalments>").append(4 + i).append("</nrOfInstalments>\n")
                      .append("        <cbFreqOfInstalments>01</cbFreqOfInstalments>\n")
                      .append("        <cbPerformanceStatus>04</cbPerformanceStatus>\n")
                      .append("        <totalAmountOverdue>").append(new BigDecimal(20000 + i * 500)).append("</totalAmountOverdue>\n")
                      .append("        <principalAmountOverdue>").append(new BigDecimal(18000 + i * 450)).append("</principalAmountOverdue>\n")
                      .append("        <regularInterestAmountOverdue>100.00</regularInterestAmountOverdue>\n")
                      .append("        <interestOnArrearsAmountOverdue>80.00</interestOnArrearsAmountOverdue>\n")
                      .append("        <feesAmountOverdue>10.00</feesAmountOverdue>\n")
                      .append("        <lateFeesAmountOverdue>10.00</lateFeesAmountOverdue>\n")
                      .append("        <daysPastDue>").append(80 + i).append("</daysPastDue>\n")
                      .append("        <lastUnpaidObligationDueDate>2011-04-29</lastUnpaidObligationDueDate>\n")
                      .append("        <overallExposure>").append(new BigDecimal(20000 + i * 500)).append("</overallExposure>\n")
                      .append("        <installmentPastDue>").append(4 + i).append("</installmentPastDue>\n")
                      .append("        <cbCustomerInternalStatus>02</cbCustomerInternalStatus>\n")
                      .append("        <cbUnpaidReason>12345</cbUnpaidReason>\n")
                      .append("        <VehiclesNumber>0</VehiclesNumber>\n")
                      .append("        <name>CO</name>\n")
                      .append("        <surname>CTI</surname>\n")
                      .append("        <schedulePayments>\n")
                      .append("            <schedulePayment>\n")
                      .append("                <dateScheduledPayment>2011-04-29</dateScheduledPayment>\n")
                      .append("                <totAmount>").append(new BigDecimal(2000 + i * 100)).append("</totAmount>\n")
                      .append("                <principalAmount>").append(new BigDecimal(1800 + i * 90)).append("</principalAmount>\n")
                      .append("                <totAmountOverdue>").append(new BigDecimal(2000 + i * 100)).append("</totAmountOverdue>\n")
                      .append("                <principalAmountOverdue>").append(new BigDecimal(1800 + i * 90)).append("</principalAmountOverdue>\n")
                      .append("                <regularInterestAmountOverdue>100.00</regularInterestAmountOverdue>\n")
                      .append("                <nrDaysPastDue>").append(80 + i).append("</nrDaysPastDue>\n")
                      .append("                <instalmentNumber>").append(installmentNumber).append("</instalmentNumber>\n")
                      .append("            </schedulePayment>\n")
                      .append("        </schedulePayments>\n")
                      .append("        <repaymentHistories>\n")
                      .append("            <repaymentHistory>\n")
                      .append("                <paymentAmount>").append(new BigDecimal(2000 + i * 100)).append("</paymentAmount>\n")
                      .append("                <progressiveNumber>").append(installmentNumber).append("</progressiveNumber>\n")
                      .append("                <documentNumber>").append("0").append("</documentNumber>\n")
                      .append("                <cause>").append("TB_P_P").append("</cause>\n")
                      .append("                <paymentRegistrationDate>").append("2011-03-30").append("</paymentRegistrationDate>\n")
                      .append("                <paymentDueDate>").append("2011-04-29").append("</paymentDueDate>\n")
                      .append("                <externalId>").append(externalId).append("</externalId>\n")
                    .append("                <rowNumber>").append("0").append("</rowNumber>\n")
                    .append("                <principalAmountOverdue>").append("1800.00").append("</principalAmountOverdue>\n")
                    .append("                <standardView>").append("1").append("</standardView>\n")
                    .append("                <cbVisibleYN>").append("Y").append("</cbVisibleYN>\n")
                      .append("            </repaymentHistory>\n")
                      .append("        </repaymentHistories>\n")
                      .append("    </creditProduct>\n");
            xmlBuilder.append("</roleCP>\n");
        }

        // XML root and structure end
        //xmlBuilder.append("</roleCP>");

        // Output the XML
        System.out.println(xmlBuilder.toString());
    }
}
