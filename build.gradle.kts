plugins {
	java
	jacoco
	alias(libs.plugins.springBoot)
	alias(libs.plugins.spotless)
}

group = "io.github.rrv1987"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(25)
	}
}

spotless {
	java {
		googleJavaFormat().aosp()
		removeUnusedImports()
		trimTrailingWhitespace()
		endWithNewline()
	}
}

jacoco {
	toolVersion = libs.versions.jacoco.get()
}

repositories {
	mavenCentral()
}

dependencies {
	// Dependency Management (BOMs)
	implementation(platform(libs.spring.boot.bom))
	implementation(platform(libs.spring.modulith.bom))
	developmentOnly(platform(libs.spring.boot.bom))
	annotationProcessor(platform(libs.spring.boot.bom))
	testAnnotationProcessor(platform(libs.spring.boot.bom))

	// Application Dependencies
	implementation(libs.bundles.spring.boot.starters)
	implementation(libs.bundles.spring.modulith.starters)
	implementation(libs.flyway.postgresql)
	implementation(libs.springdoc.openapi.ui)

	// Code Generation
	compileOnly(libs.lombok)
	annotationProcessor(libs.lombok)
	testCompileOnly(libs.lombok)
	testAnnotationProcessor(libs.lombok)

	// Development & Runtime
	developmentOnly(libs.spring.boot.docker.compose)
	runtimeOnly(libs.postgresql)
	runtimeOnly(libs.spring.modulith.runtime)

	// Testing
	testImplementation(libs.bundles.testing.core)
	testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.withType<Test> {
	useJUnitPlatform()
	finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
	dependsOn(tasks.test)

	reports {
		xml.required = true
		html.required = true
	}
}

tasks.check {
	dependsOn(tasks.spotlessCheck)
	dependsOn(tasks.jacocoTestReport)
}
