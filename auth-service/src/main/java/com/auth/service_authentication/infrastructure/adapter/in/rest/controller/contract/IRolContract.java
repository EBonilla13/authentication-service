package com.auth.service_authentication.infrastructure.adapter.in.rest.controller.contract;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("api/v1/rol")
@Validated
public interface IRolContract extends IBaseContract{
}
