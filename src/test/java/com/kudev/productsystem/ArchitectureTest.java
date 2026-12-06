package com.kudev.productsystem;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(
        packages = "com.kudev.productsystem",
        importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

    private static final String DOMAIN = "com.kudev.productsystem.domain..";
    private static final String APPLICATION = "com.kudev.productsystem.application..";
    private static final String INFRASTRUCTURE = "com.kudev.productsystem.infrastructure..";
    private static final String WEB = "com.kudev.productsystem.web..";

    @ArchTest
    static final ArchRule domainIsIndependent =
            noClasses().that().resideInAPackage(DOMAIN)
                    .should().dependOnClassesThat().resideInAnyPackage(
                            APPLICATION, INFRASTRUCTURE, WEB,
                            "org.springframework..", "jakarta.persistence..", "org.hibernate..");

    @ArchTest
    static final ArchRule applicationDoesNotKnowOuterLayers =
            noClasses().that().resideInAPackage(APPLICATION)
                    .should().dependOnClassesThat().resideInAnyPackage(
                            INFRASTRUCTURE, WEB,
                            "org.springframework.data..", "jakarta.persistence..", "org.hibernate..", "org.springframework.security..");

    @ArchTest
    static final ArchRule webDoesNotTouchInfrastructure =
            noClasses().that().resideInAPackage(WEB)
                    .should().dependOnClassesThat().resideInAPackage(INFRASTRUCTURE);

    @ArchTest
    static final ArchRule infrastructureDoesNotTouchWeb =
            noClasses().that().resideInAPackage(INFRASTRUCTURE)
                    .should().dependOnClassesThat().resideInAPackage(WEB);
}