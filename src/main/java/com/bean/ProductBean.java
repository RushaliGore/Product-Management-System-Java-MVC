package com.bean;

import java.io.Serializable;

public class ProductBean implements Serializable
{
    String p_code;
    String p_name;
    String p_comapny;
    int p_price;
    int p_qty;
    
    public ProductBean() {
    	
    }

	public String getP_code() {
		return p_code;
	}

	public void setP_code(String p_code) {
		this.p_code = p_code;
	}

	public String getP_name() {
		return p_name;
	}

	public void setP_name(String p_name) {
		this.p_name = p_name;
	}

	public String getP_comapny() {
		return p_comapny;
	}

	public void setP_comapny(String p_comapny) {
		this.p_comapny = p_comapny;
	}

	public int getP_price() {
		return p_price;
	}

	public void setP_price(int p_price) {
		this.p_price = p_price;
	}

	public int getP_qty() {
		return p_qty;
	}

	public void setP_qty(int p_qty) {
		this.p_qty = p_qty;
	}
    
}
