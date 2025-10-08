package com.lothrazar.simpletomb.data;
public enum TombCommands {

  RESTORE, LIST, DELETE, KEY, PLACE;

  @Override
  public String toString() {
    return this.name().toLowerCase();
  }
}
