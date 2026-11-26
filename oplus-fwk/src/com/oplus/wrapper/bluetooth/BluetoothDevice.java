package com.oplus.wrapper.bluetooth;

public class BluetoothDevice {
    private final android.bluetooth.BluetoothDevice mBluetoothDevice;

    public BluetoothDevice(android.bluetooth.BluetoothDevice bluetoothDevice) {
        this.mBluetoothDevice = bluetoothDevice;
    }

    public static boolean cancelBondProcess(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.cancelBondProcess();
    }

    public static int connect(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.connect();
    }

    public static boolean createBond(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.createBond();
    }

    public static boolean createBond(android.bluetooth.BluetoothDevice bluetoothDevice, int transport) {
        return bluetoothDevice.createBond(transport);
    }

    public static int disconnect(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.disconnect();
    }

    public static int getBatteryLevel(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.getBatteryLevel();
    }

    public static int getMessageAccessPermission(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.getMessageAccessPermission();
    }

    public static byte[] getMetadata(android.bluetooth.BluetoothDevice bluetoothDevice, int key) {
        return bluetoothDevice.getMetadata(key);
    }

    public static int getPhonebookAccessPermission(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.getPhonebookAccessPermission();
    }

    public static boolean isBondingInitiatedLocally(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.isBondingInitiatedLocally();
    }

    public static boolean isConnected(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.isConnected();
    }

    public static boolean removeBond(android.bluetooth.BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.removeBond();
    }

    public static boolean setMessageAccessPermission(android.bluetooth.BluetoothDevice bluetoothDevice, int value) {
        return bluetoothDevice.setMessageAccessPermission(value);
    }

    public static boolean setPhonebookAccessPermission(android.bluetooth.BluetoothDevice bluetoothDevice, int value) {
        return bluetoothDevice.setPhonebookAccessPermission(value);
    }

    public boolean cancelBondProcess() {
        return this.mBluetoothDevice.cancelBondProcess();
    }

    public int connect() {
        return this.mBluetoothDevice.connect();
    }

    public boolean createBond() {
        return this.mBluetoothDevice.createBond();
    }

    public boolean createBond(int transport) {
        return this.mBluetoothDevice.createBond(transport);
    }

    public int disconnect() {
        return this.mBluetoothDevice.disconnect();
    }

    public int getBatteryLevel() {
        return this.mBluetoothDevice.getBatteryLevel();
    }

    public int getMessageAccessPermission() {
        return this.mBluetoothDevice.getMessageAccessPermission();
    }

    public byte[] getMetadata(int key) {
        return this.mBluetoothDevice.getMetadata(key);
    }

    public int getPhonebookAccessPermission() {
        return this.mBluetoothDevice.getPhonebookAccessPermission();
    }

    public boolean isBondingInitiatedLocally() {
        return this.mBluetoothDevice.isBondingInitiatedLocally();
    }

    public boolean isConnected() {
        return this.mBluetoothDevice.isConnected();
    }

    public boolean removeBond() {
        return this.mBluetoothDevice.removeBond();
    }

    public boolean setMessageAccessPermission(int value) {
        return this.mBluetoothDevice.setMessageAccessPermission(value);
    }

    public boolean setPhonebookAccessPermission(int value) {
        return this.mBluetoothDevice.setPhonebookAccessPermission(value);
    }
}
