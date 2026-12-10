# Changelog

<!-- One section per release, newest first, headed `## <version>` exactly (release.yml finds the notes by it and
     stops if the section is missing). It is the GitHub release's notes, so write it for the people who use the
     library, in plain words: a sentence on what the release brings; `### Highlights`, what's new and why it
     matters; `### Upgrading from <last version>`, what they must do or will notice (skip it when nothing changes for
     them); `### Fixes`, the main ones in a line each. Leave out internals (review ids, test names, classes a user
     never sees); the commits and the docs hold the detail. Commit the section before release:prepare, so the tag
     holds it. Each section names the JDK the release was built on, in full (`java -version`): the pull request
     before a release adds it. Links are absolute: the section becomes the release page, where a relative link does
     not resolve. -->

## 3.1.2

No change to the library's code or API since 3.1.1. It is the first release made by the `Release` workflow on
GitHub Actions: signed with a release signing subkey of the same key as before (fingerprint
`91AC8EF67A3C2615B47B68C7D25CC8C8B6DAF1D4`) and published to Maven Central. Built on JDK 27.0.1 (Temurin), the
JDK of 3.1.0 and 3.1.1.

## 3.1.1

JSpecify no longer reaches your project. No API changes.

### Highlights

- **No JSpecify in your build.** It is an optional dependency now, and the module declares
  `requires static org.jspecify` without `transitive`. Java users get no extra jar and no warnings; a JPMS module
  compiles against the library without JSpecify (with 3.1.0 that failed with `module not found: org.jspecify`).
- **Kotlin keeps the non-null types.** Kotlin reads `@NullMarked` from the library's class files; no JSpecify
  dependency is needed. Add one only to use its annotations in your own code.

### Build

Built on JDK 27.0.1 (`openjdk version "27.0.1.0.3"`), Maven 3.10.2, reproducible: a rebuild of `v3.1.1` on the same
JDK gives these bytes.

| File | SHA-256 |
|---|---|
| `service-provider-api-3.1.1.jar` | `b5cc58e326bb220dec5c08cf5ad88f9b4db49fde481612357b3d727fefdee439` |
| `service-provider-api-3.1.1-sources.jar` | `5f072ebc58958cda70fa10289ac6ed2317f88d7021e683813940d5f115aeec31` |
| `service-provider-api-3.1.1-javadoc.jar` | `295b4bb1c0d917bbf9a53f9bde6dbee9d088d3ecc2863cec35a253b9923bf46d` |

## 3.1.0

A way to list the installed providers, and a null-marked API for Kotlin. Code that compiles against 3.0.x compiles
and runs against 3.1.0.

### Highlights

- **New: `ProviderConfigurator.providerNames(...)`** lists the names of the installed providers of a service,
  sorted, without instantiating any of them. Use it to report or check what is installed.
- **Null-marked API for Kotlin (and other nullness checkers).** The package is `@NullMarked` with
  [JSpecify](https://jspecify.dev): Kotlin sees parameters and return values as non-null types.

### Upgrading from 3.0.1

- A provider whose `@ProviderName` is blank is now a `ProviderException` (it could never be selected before), and
  `new ProviderException(null)` throws `NullPointerException`.

### Build

Built with JDK 27.0.1 (class files target Java 17), Maven 3.10.2. The jars are reproducible from the tag `v3.1.0`;
a rebuild matched Maven Central:

| File | SHA-256 |
|---|---|
| `service-provider-api-3.1.0.jar` | `180d46e6a677a7a56e3687bcc8ceda2214281341d3246b530bfe6d0b7bf73bd1` |
| `service-provider-api-3.1.0-sources.jar` | `a02dd743033561dbe9b14d1e1cf3dec96dc38bb5dc04dea5ddb29db65b1fdc6c` |
| `service-provider-api-3.1.0-javadoc.jar` | `3ee48a2682c9b2c8694b33f5ddc585aaad01937d835fc18db63f7fe9e8d266e7` |

The first release tagged with a `v`; earlier tags keep their names.

## 3.0.1

No change to the library: the code is the same as 3.0.0, so there is no need to upgrade for behaviour. It is the
first reproducible release: its jars can be rebuilt from the `3.0.1` tag byte for byte, on JDK 27 (the class files
target Java 17).

| File | SHA-256 |
|---|---|
| `service-provider-api-3.0.1.jar` | `54ad51ca6d9425b1715b59e8e3d8fa7c21a3274dc707bd70688f604c913f98ba` |
| `service-provider-api-3.0.1-sources.jar` | `6d6ca28ff0ec2cf3bc20092680c9427da6e0b219e65ff44a88f672f138d583d6` |
| `service-provider-api-3.0.1-javadoc.jar` | `866ee512a8c5b1fbb98cb821d470e7d0e5aee5d05a6bdeb4733bd5193b2f734f` |

## 3.0.0

A rewrite on Java 17 and the standard `java.util.ServiceLoader`, published through the Central Portal. A breaking
release: see [Migrating from 2.x](https://github.com/descoped/service-provider-api/blob/master/README.md#migrating-from-2x).

### Highlights

- **Java 17 and JPMS**: a named module, `io.descoped.service.provider.api`, that also works on the class path.
- **Standard service loading**: providers are found with `ServiceLoader` only, by the name in `@ProviderName`;
  only the chosen provider is instantiated.
- **New API**: `configure(Class, providerName, configuration)`, errors as `ProviderException`, and
  `configure(ServiceLoader, ...)` for a loader of your own.
