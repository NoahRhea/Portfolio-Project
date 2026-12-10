# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## 2026.11.08

### Added

- designed a fretboard component

## 2026.11.09

### Added

- Designed a proof of concept for the Fretboard component in FretboardDemo.java

## 2026.12.07

### Added

- Designed kernel and enhanced interfaces for Fretboard component.
- Created Position record and Note enum as helpers for Fretboard implementation.
- Secondary method Note noteAt(Position pos).

## 2026.12.08

### Added

- New kernel method getTuning() to help with secondary methods.
- FretboardSecondary common methods -- toString(), equals(), hashCode().

## 2026.12.09

### Added

- Implemented kernel methods changeTuning(), stringCount(), fretCount(),
    tuningOf(), and getTuning() in Fretboard1.
- Implemented test cases for each method and constructor in Fretboard.
- Implemented Two Example uses for the Component in FretboardUseOne and
    FretboardUseTwo.

### Updated

- The Fretboard and FretboardKernel inertface javadoc.
- The Fretboard1 and Fretboard Secondary interface javadoc.
- Reworked the files so the project was more organized.
