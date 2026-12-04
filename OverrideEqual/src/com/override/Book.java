package com.override;

public class Book {


	    int id;
	    String name;

	    Book(int id, String name) {
	        this.id = id;
	        this.name = name;
	    }

	    @Override
	    public boolean equals(Object obj) {

	        Book b = (Book) obj;

	        return this.id == b.id && this.name.equals(b.name);
	    }
	}

	
	

