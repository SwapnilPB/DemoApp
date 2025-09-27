package com.swap.DemoApp;

public class Dev {

	private Computer comp;

	public Dev() {
		System.out.println("Dev constructor");
	}

	public void build() {
		comp.compile();
		System.out.println("Working on awesome project");
	}

	public Computer getComp() {
		return comp;
	}

	public void setComp(Computer comp) {
		this.comp = comp;
	}

}
