/*
  Prueba unitaria del ClienteService.

  Verifica que el servicio se cree correctamente en el entorno de Angular
  usando TestBed.
*/

import { TestBed } from '@angular/core/testing';

import { ClienteService } from './cliente-service';

describe('ClienteService', () => {
  let service: ClienteService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClienteService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
