import { Injectable, signal } from '@angular/core';
@Injectable({ providedIn: 'root' }) export class LoadingService { readonly cargando = signal(false); private pendientes = 0; iniciar(): void { this.pendientes++; this.cargando.set(true); } terminar(): void { this.pendientes = Math.max(0, this.pendientes - 1); this.cargando.set(this.pendientes > 0); } }
