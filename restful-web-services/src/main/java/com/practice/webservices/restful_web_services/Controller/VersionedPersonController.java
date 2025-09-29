package com.practice.webservices.restful_web_services.Controller;

import com.practice.webservices.restful_web_services.Entity.Name;
import com.practice.webservices.restful_web_services.Entity.PersonV1;
import com.practice.webservices.restful_web_services.Entity.PersonV2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersionedPersonController {

    @GetMapping("/v1/person")
    public PersonV1 getPerson(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping("v2/person")
    public PersonV2 getPersonDetails(){
        return new PersonV2(new Name("Bob", "Charlie"));
    }

    @GetMapping(path = "/person", params = "version=1")
    public PersonV1 getPersonDetailsPathParam(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping(path = "/person", params = "version=2")
    public PersonV2 getPersonDetailsPathParamV2(){
        return new PersonV2(new Name("Bob", "Charlie"));
    }

    @GetMapping(path = "/person/header", headers = "X-API-VERSION=1")
    public PersonV1 getFirstVersionPersonByHeaders(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping(path = "/person/header", headers = "X-API-VERSION=2")
    public PersonV2 getSecondVersionPersonByHeaders(){
        return new PersonV2(new Name("Bob", "Charlie"));
    }
}
