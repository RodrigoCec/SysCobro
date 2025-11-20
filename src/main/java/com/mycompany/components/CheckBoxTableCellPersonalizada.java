package com.mycompany.components;

import com.mycompany.models.EstadoPagos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;

public class CheckBoxTableCellPersonalizada extends TableCell<EstadoPagos, Boolean> {
    private final CheckBox checkBox;
    private final TableColumn<EstadoPagos, Boolean> column;
    
    public CheckBoxTableCellPersonalizada(TableColumn<EstadoPagos, Boolean> column) {
        this.column = column;
        this.checkBox = new CheckBox();
        
        // Configurar el checkbox con tamaño más grande
        checkBox.setDisable(false);
        checkBox.setStyle("-fx-font-size: 20px; -fx-padding: 10px;");
        
        // Manejar cambios en el checkbox
        checkBox.setOnAction(event -> {
            EstadoPagos item = getTableRow().getItem();
            if (item != null) {
                // Verificar si el mes está habilitado antes de permitir cambios
                boolean isHabilitado = isMesHabilitado(item, column);
                if (isHabilitado) {
                    // Actualizar el valor directamente
                    updateItemValue(item, checkBox.isSelected());
                } else {
                    // Si no está habilitado, revertir el cambio
                    checkBox.setSelected(!checkBox.isSelected());
                }
            }
        });
    }
    
    private boolean isMesHabilitado(EstadoPagos item, TableColumn<EstadoPagos, Boolean> column) {
        if (item == null) return false;
        
        // Determinar qué mes es esta columna
        if (column.getId() != null) {
            switch (column.getId().toLowerCase()) {
                case "enerocolumn": return item.isEneroHabilitado();
                case "febrerocolumn": return item.isFebreroHabilitado();
                case "marzocolumn": return item.isMarzoHabilitado();
                case "abrilcolumn": return item.isAbrilHabilitado();
                case "mayocolumn": return item.isMayoHabilitado();
                case "juniocolumn": return item.isJunioHabilitado();
                case "juliocolumn": return item.isJulioHabilitado();
                case "agostocolumn": return item.isAgostoHabilitado();
                case "septiembrecolumn": return item.isSeptiembreHabilitado();
                case "octubrecolumn": return item.isOctubreHabilitado();
                case "noviembrecolumn": return item.isNoviembreHabilitado();
                case "diciembrecolumn": return item.isDiciembreHabilitado();
                default: return true;
            }
        }
        return true;
    }
    
    private void updateItemValue(EstadoPagos item, boolean value) {
        if (item == null) return;
        
        // Actualizar el valor del mes correspondiente
        if (column.getId() != null) {
            switch (column.getId().toLowerCase()) {
                case "enerocolumn": item.setEnero(value); break;
                case "febrerocolumn": item.setFebrero(value); break;
                case "marzocolumn": item.setMarzo(value); break;
                case "abrilcolumn": item.setAbril(value); break;
                case "mayocolumn": item.setMayo(value); break;
                case "juniocolumn": item.setJunio(value); break;
                case "juliocolumn": item.setJulio(value); break;
                case "agostocolumn": item.setAgosto(value); break;
                case "septiembrecolumn": item.setSeptiembre(value); break;
                case "octubrecolumn": item.setOctubre(value); break;
                case "noviembrecolumn": item.setNoviembre(value); break;
                case "diciembrecolumn": item.setDiciembre(value); break;
            }
        }
        
        // Notificar al controlador principal que se actualizó la calculadora
        // Esto se manejará a través de listeners en el controlador principal
    }
    
    @Override
    protected void updateItem(Boolean item, boolean empty) {
        super.updateItem(item, empty);
        
        if (empty || item == null) {
            setGraphic(null);
        } else {
            EstadoPagos estadoPago = getTableRow().getItem();
            if (estadoPago != null) {
                checkBox.setSelected(item);
                boolean isHabilitado = isMesHabilitado(estadoPago, column);
                checkBox.setDisable(!isHabilitado);
                
                if (!isHabilitado) {
                    checkBox.setStyle("-fx-font-size: 20px; -fx-padding: 10px; -fx-opacity: 0.5;");
                } else {
                    checkBox.setStyle("-fx-font-size: 20px; -fx-padding: 10px;");
                }
                setGraphic(checkBox);
            } else {
                setGraphic(null);
            }
        }
    }
} 