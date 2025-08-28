package com;

import java.util.ArrayList;
import java.util.List;

public class CustomerExtVO {
    static List<String> listOfCustomer;

    public static List<String> getListOfCustomer() {
        listOfCustomer = new ArrayList<>();
        listOfCustomer.add("SS_21_07_2025_A1");
        listOfCustomer.add("SS_21_07_2025_A2");
        listOfCustomer.add("SS_21_07_2025_A3");
        listOfCustomer.add("SS_21_07_2025_A4");
        listOfCustomer.add("SS_21_07_2025_A5");
        listOfCustomer.add("-----------------------");
        listOfCustomer.add("VT_24062022_C1");
        listOfCustomer.add("1006704254_E");
        listOfCustomer.add("VT_26062023_C1");
        listOfCustomer.add("1001845459_E");
        listOfCustomer.add("1000000450_G");
        listOfCustomer.add("VT_17072023_C1");
        listOfCustomer.add("VT_17072023_C20");
        listOfCustomer.add("1000251263_E");
        listOfCustomer.add("VT_24062022_C3");
        listOfCustomer.add("VT_24062022_C4");
        listOfCustomer.add("DB_24062022_C2");
        listOfCustomer.add("VT_14072023_C6");
        listOfCustomer.add("VT_14072023_C5");
        listOfCustomer.add("VT_12072023_C3");
        listOfCustomer.add("VT_17072023_C24");
        listOfCustomer.add("1001126536_E");
        listOfCustomer.add("1002013996_E");
        listOfCustomer.add("1001404677_E");
        listOfCustomer.add("1001370775_E");
        listOfCustomer.add("1000133178_E");
        listOfCustomer.add("1000098872_E");
        listOfCustomer.add("1006452886_E");
        listOfCustomer.add("1006577660_E");
        listOfCustomer.add("1006714366_E");
        listOfCustomer.add("1000000480_G");
        listOfCustomer.add("VT_24032023_C1");
        listOfCustomer.add("1000056731_E");
        listOfCustomer.add("1000113819_E");
        listOfCustomer.add("1000038067_E");
        listOfCustomer.add("1000877724_E");
        listOfCustomer.add("1006451638_E");
        listOfCustomer.add("1006709699_E");
        listOfCustomer.add("DB_04032022_C1");
        listOfCustomer.add("1001234452_E");
        listOfCustomer.add("1000274832_E");
        listOfCustomer.add("1000809055_E");
        listOfCustomer.add("1000045296_E");
        listOfCustomer.add("1001810155_E");
        return listOfCustomer;
    }


    public static void main(String[] args) {
        generateCustomerIdExternal().forEach(s ->{
            String results = s.split("CU")[1];
            System.out.println(
                    //"('123456', '987654', NEWID(), 'OK', 1, '"+
                    results
                    //+"'),"
            );

        });
    }

    public static List<String> generateCustomerIdExternal(){
        listOfCustomer = new ArrayList<>();
        listOfCustomer.add("CU1000184234_E");
         
        listOfCustomer.add("CU1000197370_E");
         
        listOfCustomer.add("CU1000480170_E");
         
        listOfCustomer.add("CU1000500875_E");
         
        listOfCustomer.add("CU1000893609_E");
         
        listOfCustomer.add("CU1000936743_E");
         
        listOfCustomer.add("CU1000969162_E");
         
        listOfCustomer.add("CU1001106908_E");
         
        listOfCustomer.add("CU1001417462_E");
         
        listOfCustomer.add("CU1001446658_E");
         
        listOfCustomer.add("CU1001524046_E");
         
        listOfCustomer.add("CU1001585698_E");
         
        listOfCustomer.add("CU1001750609_E");
         
        listOfCustomer.add("CU1001828787_E");
         
        listOfCustomer.add("CU1001913772_E");
         
        listOfCustomer.add("CU1001987877_E");
         
        listOfCustomer.add("CU1002030733_E");
         
        listOfCustomer.add("CU1002089418_E");
         
        listOfCustomer.add("CU1002113779_E");
         
        listOfCustomer.add("CU1002253366_E");
         
        listOfCustomer.add("CU1002347035_E");
         
        listOfCustomer.add("CU1002490172_E");
         
        listOfCustomer.add("CU1002512749_E");
         
        listOfCustomer.add("CU1002583058_E");
         
        listOfCustomer.add("CU1002688451_E");
         
        listOfCustomer.add("CU1002786883_E");
         
        listOfCustomer.add("CU1002808263_E");
         
        listOfCustomer.add("CU1002896556_E");
         
        listOfCustomer.add("CU1002942531_A");
         
        listOfCustomer.add("CU1002976154_E");
         
        listOfCustomer.add("CU1003050191_E");
         
        listOfCustomer.add("CU1003156515_E");
         
        listOfCustomer.add("CU1003159542_A");
         
        listOfCustomer.add("CU1003254249_A");
         
        listOfCustomer.add("CU1003475230_E");
         
        listOfCustomer.add("CU1003731663_E");
         
        listOfCustomer.add("CU1005013897_E");
         
        listOfCustomer.add("CU1005062164_E");
         
        listOfCustomer.add("CU1005112628_E");
         
        listOfCustomer.add("CU1005128428_E");
         
        listOfCustomer.add("CU1005154275_E");
         
        listOfCustomer.add("CU1005427461_E");
         
        listOfCustomer.add("CU1005646453_E");
         
        listOfCustomer.add("CU1005799278_E");
         
        listOfCustomer.add("CU1006360483_E");
         
        listOfCustomer.add("CU1006495708_E");
         
        listOfCustomer.add("CU1006556878_E");
         
        listOfCustomer.add("CU1006559940_E");
         
        listOfCustomer.add("CU1006748270_E");
         
        listOfCustomer.add("CU1006754084_E");
         
        listOfCustomer.add("CU1006894866_E");
         
        listOfCustomer.add("CU1006938913_E");
         
        listOfCustomer.add("CU1007067891_E");
         
        listOfCustomer.add("CU1007100122_E");
         
        listOfCustomer.add("CU1007124900_E");
         
        listOfCustomer.add("CU1007355959_E");
         
        listOfCustomer.add("CU1007437518_E");
         
        listOfCustomer.add("CU1007863149_E");
         
        listOfCustomer.add("CU1007896722_E");
         
        listOfCustomer.add("CU1007915661_E");
         
        listOfCustomer.add("CU1007933994_A");
         
        listOfCustomer.add("CU1007934938_E");
         
        listOfCustomer.add("CU1008515242_E");
         
        listOfCustomer.add("CU1008515507_E");
         
        listOfCustomer.add("CU1008516159_E");
         
        listOfCustomer.add("CU1008561748_E");
         
        listOfCustomer.add("CU1008596312_E");
         
        listOfCustomer.add("CU1008675994_E");
         
        listOfCustomer.add("CU1008715441_E");
         
        listOfCustomer.add("CU1008735644_A");
         
        listOfCustomer.add("CU1008775064_E");
         
        listOfCustomer.add("CU1008838367_A");
         
        listOfCustomer.add("CU1008852648_E");
         
        listOfCustomer.add("CU1008870712_E");
         
        listOfCustomer.add("CU1008933637_E");
         
        listOfCustomer.add("CU1008938567_E");
         
        listOfCustomer.add("CU1009054436_E");
         
        listOfCustomer.add("CU1009174930_E");
         
        listOfCustomer.add("CU1009280845_E");
         
        listOfCustomer.add("CU1009293963_A");
         
        listOfCustomer.add("CU1009315701_E");
         
        listOfCustomer.add("CU1009387434_E");
         
        listOfCustomer.add("CU1009397716_E");
         
        listOfCustomer.add("CU1009407528_E");
         
        listOfCustomer.add("CU1009437534_E");
         
        listOfCustomer.add("CU1009494333_E");
         
        listOfCustomer.add("CU1009610294_E");
         
        listOfCustomer.add("CU1009705935_E");
         
        listOfCustomer.add("CU1009770180_E");
         
        listOfCustomer.add("CU1009883279_E");
         
        listOfCustomer.add("CU1010173513_E");
         
        listOfCustomer.add("CU1010175289_E");
         
        listOfCustomer.add("CU1010326672_E");
         
        listOfCustomer.add("CU1010506414_E");
         
        listOfCustomer.add("CU1010517067_E");
         
        listOfCustomer.add("CU1010547301_E");
         
        listOfCustomer.add("CU1010566535_E");
         
        listOfCustomer.add("CU1010600587_E");
         
        listOfCustomer.add("CU1010639686_E");
         
        listOfCustomer.add("CU1010655167_E");
         
        listOfCustomer.add("CU1010998858_E");
         
        listOfCustomer.add("CU1011007857_E");
         
        listOfCustomer.add("CU1011089023_E");
         
        listOfCustomer.add("CU1011094444_E");
         
        listOfCustomer.add("CU1011150147_E");
         
        listOfCustomer.add("CU1011191736_E");
         
        listOfCustomer.add("CU1011199024_E");
         
        listOfCustomer.add("CU1011237959_E");
         
        listOfCustomer.add("CU1011239330_E");
         
        listOfCustomer.add("CU1011282407_E");
         
        listOfCustomer.add("CU1011282565_E");
         
        listOfCustomer.add("CU1011283244_E");
         
        listOfCustomer.add("CU1011283971_E");
         
        listOfCustomer.add("CU1011289385_E");
         
        listOfCustomer.add("CU1011295117_E");
         
        listOfCustomer.add("CU1011327239_E");
         
        listOfCustomer.add("CU1011354122_E");
         
        listOfCustomer.add("CU1011355593_E");
         
        listOfCustomer.add("CU1011356570_E");
         
        listOfCustomer.add("CU1011359060_E");
         
        listOfCustomer.add("CU1011395941_E");
         
        listOfCustomer.add("CU1011399713_E");
         
        listOfCustomer.add("CU1011416674_E");
         
        listOfCustomer.add("CU1011418344_E");
         
        listOfCustomer.add("CU1011426719_E");
         
        listOfCustomer.add("CU1011607404_E");
         
        listOfCustomer.add("CU1011617042_E");
         
        listOfCustomer.add("CU1011635587_E");
         
        listOfCustomer.add("CU1011642712_E");
         
        listOfCustomer.add("CU1011650653_E");
         
        listOfCustomer.add("CU1011679442_E");
         
        listOfCustomer.add("CU1011758561_E");
         
        listOfCustomer.add("CU1011780794_E");
         
        listOfCustomer.add("CU1011892645_A");
         
        listOfCustomer.add("CU1011984800_E");
         
        listOfCustomer.add("CU1012153941_E");
         
        listOfCustomer.add("CU1012158465_E");
         
        listOfCustomer.add("CU1012161547_E");
         
        listOfCustomer.add("CU1012176475_E");
         
        listOfCustomer.add("CU1012188291_E");
         
        listOfCustomer.add("CU1012192394_E");
         
        listOfCustomer.add("CU1012209038_E");

        listOfCustomer.add("CU1012212035_E");
         
        return listOfCustomer;
    }
}


