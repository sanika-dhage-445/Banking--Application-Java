package com.aspect;

import com.ServiceImpl.AccountserviceImpl;
import com.services.AccountServices;

//services for business logic

public class objectProvider {

	public static AccountServices createObject()
	
	{
		return new AccountserviceImpl();
	}

}
