import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, RouterStateSnapshot, Router, UrlTree } from '@angular/router';
import { Observable } from 'rxjs';
import { AuthService } from '../services/auth.service';
import { Role } from '../models/auth.models';

@Injectable({
    providedIn: 'root'
})
export class AuthGuard implements CanActivate {

    constructor(private authService: AuthService, private router: Router) { }

    canActivate(
        route: ActivatedRouteSnapshot,
        state: RouterStateSnapshot): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {

        if (this.authService.isLoggedIn()) {
            const userRole = this.authService.getRole();

            // Check if route has expected roles
            const expectedRoles = route.data['roles'] as Role[];

            if (expectedRoles && expectedRoles.length > 0) {
                if (userRole && expectedRoles.includes(userRole)) {
                    return true;
                } else {
                    // Redirect to appropriate dashboard based on actual role
                    return this.redirectBasedOnRole(userRole);
                }
            }
            return true;
        }

        // Not logged in, redirect to login
        return this.router.createUrlTree(['/login']);
    }

    private redirectBasedOnRole(role: Role | null): UrlTree {
        if (role === Role.ADMIN) return this.router.createUrlTree(['/admin']);
        if (role === Role.STAFF) return this.router.createUrlTree(['/staff']);
        if (role === Role.STUDENT) return this.router.createUrlTree(['/student']);
        return this.router.createUrlTree(['/login']);
    }
}
