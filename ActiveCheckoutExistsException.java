package com.asset.util;

public class ActiveCheckoutExistsException extends Throwable{
	public String toString(){
		return "Checkouts exist with status OUT, LOST, or DAMAGED";
	}
}
