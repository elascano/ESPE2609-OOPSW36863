import { Seat } from '../model/Seat';
import { SeatController } from '../controller/SeatController';

export class SeatView {
  private controller: SeatController;
  private formElement: HTMLFormElement;
  private tableBodyElement: HTMLTableSectionElement;

  constructor(controller: SeatController) {
    this.controller = controller;
    this.formElement = document.getElementById('seatForm') as HTMLFormElement;
    this.tableBodyElement = document.getElementById('seatTableBody') as HTMLTableSectionElement;
  }

  public async init(): Promise<void>