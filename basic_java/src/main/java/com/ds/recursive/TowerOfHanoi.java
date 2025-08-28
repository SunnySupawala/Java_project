package com.ds.recursive;

public class TowerOfHanoi {

    public void towerOfHanoi(int n, char fromPeg, char toPeg, char auxPeg){
        if(n==1){
            System.out.println("Move disk from peg"+ fromPeg + "to peg " + toPeg);
            return;
        }
        towerOfHanoi(n-1, fromPeg, auxPeg, toPeg);
        System.out.println("Move disk from peg " + fromPeg + "to peg " + toPeg);
        towerOfHanoi(n-1, auxPeg,toPeg,fromPeg);
    }
}
