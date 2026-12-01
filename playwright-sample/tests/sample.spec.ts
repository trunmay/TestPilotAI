import { test, expect } from '@playwright/test';

test.describe('Banking Application', () => {

    test.describe('Authentication', () => {

        test('should login successfully', async ({ page }) => {

            await page.setContent(`
                <h1>Welcome to Banking Dashboard</h1>
            `);

            await expect(page.locator('h1'))
                .toHaveText('Welcome to Banking Dashboard');
        });

    });

    test.describe('Payments', () => {

        test('should display payment confirmation', async ({ page }) => {

            await page.setContent(`
                <h1>Payment Failed</h1>
            `);

            await expect(page.locator('h1'))
                .toHaveText('Payment Successful', {
                    timeout: 1000
                });
        });

        test('should submit payment', async ({ page }) => {

            test.setTimeout(5000);

            await page.setContent(`
                <h1>Payment Page</h1>
            `);

            await page.getByRole('button', {
                name: 'Submit Payment'
            }).click({ timeout: 0 });
        });

    });

    test.describe('Account Management', () => {

        test.skip('should update account settings', async () => {
            // Feature not available yet.
        });

        test('should load account dashboard', async ({ page }, testInfo) => {

            const dashboardStatus = testInfo.retry === 0
                ? 'Loading Error'
                : 'Dashboard Loaded';

            await page.setContent(`
                <h1>${dashboardStatus}</h1>
            `);

            await expect(page.locator('h1'))
                .toHaveText('Dashboard Loaded', {
                    timeout: 1000
                });
        });

    });

});