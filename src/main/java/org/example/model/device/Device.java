package org.example.model.device;

/**
 * Стратегия управления устройством.
 * У пульта есть ровно один объект Device в поле {@code current}, и кнопки on/off
 * работают именно с ним. Кнопки «свет» / «жалюзи» лишь подменяют стратегию,
 * поэтому пульт не знает, какое устройство выбрано.
 */
public interface Device {
    void on();

    void off();

    boolean isOn();

    String getName();
}
