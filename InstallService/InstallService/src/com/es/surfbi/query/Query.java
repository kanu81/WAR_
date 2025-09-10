package com.es.surfbi.query;

public class Query {

	private String name;

	private String query = ""; // the query/SQL

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void appendToQuery(String query) {
		this.query += query;
	}

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}
}
