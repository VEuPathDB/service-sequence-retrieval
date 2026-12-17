import org.veupathdb.lib.gradle.container.util.Logger.Level

plugins {
  java
  alias(libs.plugins.shadow)
  alias(libs.plugins.vpdb.gradle)
}

// configure VEupathDB container plugin
containerService {
  service {
    name = "sequence-retrieval"
    projectPackage = "org.veupathdb.service.sr"
  }

  docker.imageName = "sequence-retrieval"
}

java {
  targetCompatibility = JavaVersion.VERSION_25
  sourceCompatibility = JavaVersion.VERSION_25
}

tasks.shadowJar {
  exclude("**/Log4j2Plugins.dat")
  archiveFileName.set("service.jar")
}

repositories {
  mavenCentral()
  mavenLocal()
  maven {
    name = "GitHubPackages"
    url  = uri("https://maven.pkg.github.com/veupathdb/maven-packages")
    credentials {
      username = if (extra.has("gpr.user")) extra["gpr.user"] as String? else System.getenv("GITHUB_USERNAME")
      password = if (extra.has("gpr.key")) extra["gpr.key"] as String? else System.getenv("GITHUB_TOKEN")
    }
  }
}

configurations.all {
  resolutionStrategy {
    cacheChangingModulesFor(0, TimeUnit.SECONDS)
    cacheDynamicVersionsFor(0, TimeUnit.SECONDS)
  }
}

dependencies {
  // Working with sequences
  implementation(libs.samtools)

  // Jersey
  implementation(libs.bundles.jersey)

  // SQLite
  implementation(libs.sqlite)

  // Logging
  implementation(libs.bundles.logging)
  runtimeOnly(libs.logging.log4j.slf4j)

  // VPDB Libs
  implementation(libs.fgputil)
  implementation(libs.vpdb.jaxrs.core)
  implementation(libs.vpdb.compute)
  implementation(libs.vpdb.minio)
  implementation(libs.vpdb.hashid)
  implementation(libs.vpdb.json)
  implementation(libs.picocli)

  // Unit Testing
  testImplementation(libs.bundles.testing)
  testRuntimeOnly(libs.test.junit.engine)
}
