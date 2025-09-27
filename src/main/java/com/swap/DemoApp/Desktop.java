package com.swap.DemoApp;

public class Desktop implements Computer {
	
	
	public Desktop () {
		System.out.println("Desktop constructor");
	}

	@Override
	public void compile() {
		System.out.println("compile with 404 error but faster");
	}

}
