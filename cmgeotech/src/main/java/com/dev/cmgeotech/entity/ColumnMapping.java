package com.dev.cmgeotech.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "column_mappings") // Make sure this matches your SQL exactly
public class ColumnMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mapping_id")  // PK from your schema
    private Long id;

    @Column(name = "excel_sheet", nullable = false, length = 100)
    private String excelSheet;

    @Column(name = "excel_column", nullable = false, length = 255)
    private String excelColumn;

    @Column(name = "db_table", nullable = false, length = 100)
    private String dbTable;

    @Column(name = "db_column", nullable = false, length = 100)
    private String dbColumn;

    @Column(name = "transform_notes", length = 500)
    private String transformNotes;

    @Column(name = "is_lookup", nullable = false)
    private Boolean isLookup = false;

    @Column(name = "is_computed", nullable = false)
    private Boolean isComputed = false;

    @Column(name = "is_required", nullable = false)
    private Boolean isRequired = false;

    // ---- Constructors ----
    public ColumnMapping() {
    }

    public ColumnMapping(String excelSheet, String excelColumn, String dbTable,
                         String dbColumn, String transformNotes,
                         Boolean isLookup, Boolean isComputed, Boolean isRequired) {
        this.excelSheet = excelSheet;
        this.excelColumn = excelColumn;
        this.dbTable = dbTable;
        this.dbColumn = dbColumn;
        this.transformNotes = transformNotes;
        this.isLookup = isLookup;
        this.isComputed = isComputed;
        this.isRequired = isRequired;
    }

    // ---- Getters & Setters ----
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getExcelSheet() {
        return excelSheet;
    }

    public void setExcelSheet(String excelSheet) {
        this.excelSheet = excelSheet;
    }

    public String getExcelColumn() {
        return excelColumn;
    }

    public void setExcelColumn(String excelColumn) {
        this.excelColumn = excelColumn;
    }

    public String getDbTable() {
        return dbTable;
    }

    public void setDbTable(String dbTable) {
        this.dbTable = dbTable;
    }

    public String getDbColumn() {
        return dbColumn;
    }

    public void setDbColumn(String dbColumn) {
        this.dbColumn = dbColumn;
    }

    public String getTransformNotes() {
        return transformNotes;
    }

    public void setTransformNotes(String transformNotes) {
        this.transformNotes = transformNotes;
    }

    public Boolean getIsLookup() {
        return isLookup;
    }

    public void setIsLookup(Boolean isLookup) {
        this.isLookup = isLookup;
    }

    public Boolean getIsComputed() {
        return isComputed;
    }

    public void setIsComputed(Boolean isComputed) {
        this.isComputed = isComputed;
    }

    public Boolean getIsRequired() {
        return isRequired;
    }

    public void setIsRequired(Boolean isRequired) {
        this.isRequired = isRequired;
    }
}
