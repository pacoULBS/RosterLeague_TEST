/*
 * Copyright (c), Eclipse Foundation, Inc. and its licensors.
 *
 * All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v1.0, which is available at
 * https://www.eclipse.org/org/documents/edl-v10.php
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

public class PlayerDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = -5352446961599198526L;

    private final String id;
    private final String name;
    private final String position;
    private final double salary;
    private final SortedSet<String> countries;

    public PlayerDetails(String id, String name, String position,
                         double salary, String countries) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.countries = parseCountriesString(countries);
    }

    public PlayerDetails(String id, String name, String position,
                         double salary, Set<String> countries) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
        if (countries == null || countries.isEmpty()) {
            this.countries = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        } else {
            SortedSet<String> set = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            for (String s : countries) {
                if (s != null) {
                    String t = s.trim();
                    if (!t.isEmpty()) {
                        set.add(t);
                    }
                }
            }
            this.countries = set;
        }
    }

    private SortedSet<String> parseCountriesString(String countriesStr) {
        if (countriesStr == null || countriesStr.trim().isEmpty()) {
            return new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        }
        SortedSet<String> set = Arrays.stream(countriesStr.split("\\s*[;,]\\s*"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toCollection(() -> new TreeSet<>(String.CASE_INSENSITIVE_ORDER)));
        return set;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public Set<String> getCountries() {
        return Collections.unmodifiableSortedSet(countries);
    }

    private String formatCountries() {
        if (countries == null || countries.isEmpty()) {
            return "[]";
        }
        return countries.stream()
                .map(s -> "\"" + s + "\"")
                .collect(Collectors.joining("; ", "[", "]"));
    }

    @Override
    public String toString() {
        return id + " " + name + " " + position + " " + salary + " " + formatCountries();
    }

}
