
// Archivo de pruebas unitarias del componente ClientesApp.
// No forma parte del funcionamiento de la aplicación en ejecución.
// Se utiliza únicamente para verificar que el componente se crea correctamente
// y detectar errores básicos de configuración o dependencias durante el desarrollo.

import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientesApp } from './clientes-app';

describe('ClientesApp', () => {
  let component: ClientesApp;
  let fixture: ComponentFixture<ClientesApp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ClientesApp],
    }).compileComponents();

    fixture = TestBed.createComponent(ClientesApp);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
