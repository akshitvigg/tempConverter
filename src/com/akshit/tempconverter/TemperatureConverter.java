package com.akshit.tempconverter;

public final class TemperatureConverter {
    public enum Unit {
        CELSIUS("Celsius", "°C"),
        FAHRENHEIT("Fahrenheit", "°F"),
        KELVIN("Kelvin", "K");

        private final String displayName;
        private final String symbol;

        Unit(String displayName, String symbol) {
            this.displayName = displayName;
            this.symbol = symbol;
        }

        @Override
        public String toString() {
            return displayName + " (" + symbol + ")";
        }
    }

    private TemperatureConverter() {}

    public static double convert(double value, Unit from, Unit to) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Units must not be null");
        }
        if (from == to) {
            return value;
        }

        double celsius = switch (from) {
            case CELSIUS -> value;
            case FAHRENHEIT -> fahrenheitToCelsius(value);
            case KELVIN -> kelvinToCelsius(value);
        };

        return switch (to) {
            case CELSIUS -> celsius;
            case FAHRENHEIT -> celsiusToFahrenheit(celsius);
            case KELVIN -> celsiusToKelvin(celsius);
        };
    }

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    public static double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }
}


