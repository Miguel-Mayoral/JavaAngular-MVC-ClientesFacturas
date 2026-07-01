import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FacturasApp } from './facturas-app';

describe('FacturasApp', () => {
  let component: FacturasApp;
  let fixture: ComponentFixture<FacturasApp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FacturasApp],
    }).compileComponents();

    fixture = TestBed.createComponent(FacturasApp);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
