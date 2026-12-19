package com.spring.learning.rest.Versioning.Controllers;


import com.spring.learning.rest.Versioning.Name;
import com.spring.learning.rest.Versioning.PersonV1;
import com.spring.learning.rest.Versioning.PersonV2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersioningName {

    @GetMapping("v1/person")
    public PersonV1 getFirstVersionOfPerson(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping("v2/person")
    public PersonV2 getSecondVersionOfPerson(){
        return new PersonV2(new Name("Bob", "Charlie"));
    }

    @GetMapping(path="person", params="version=1")
    public PersonV1 getFirstVersionOfPersonRequestParams(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping(path="person", params="version=2")
    public PersonV2 getSecondVersionOfPersonRequestParams(){
        return new PersonV2(new Name("Bob", "Charlie"));
    }

    @GetMapping(path="person-header", headers="X-API-HEADER=1")
    public PersonV1 getFirstVersionOfPersonRequestHeader(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping(path="person-header", headers="X-API-HEADER=2")
    public PersonV2 getSecondVersionOfPersonRequestHeader(){
        return new PersonV2(new Name("Bob", "Charlie"));
    }

    @GetMapping(path="person-accept", produces = "application/company.app-v1+json")
    public PersonV1 getFirstVersionOfPersonAcceptHeder(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping(path="person-accept", produces = "application/company.app-v2+json")
    public PersonV2 getSecondVersionOfPersonAcceptHeder(){
        return new PersonV2(new Name("Bob", "Charlie"));
    }
}
