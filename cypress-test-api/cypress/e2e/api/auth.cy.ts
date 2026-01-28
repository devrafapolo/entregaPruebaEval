import { expect } from 'chai'
/// <reference types="cypress" />

declare global{
    namespace Cypress {
      interface Chainable {
        task(event: string, arg?: any): Chainable
      }
  }
}


describe('API Demoblaze - Auth', () => {

  const baseUrl = 'https://api.demoblaze.com'
  const user = `user_${Date.now()}`
  const password = '123456'

  it('Crear nuevo usuario', () => {
    cy.request('POST', `${baseUrl}/signup`, {
      username: user,
      password: password
    }).then(res => {
      expect(res.status).to.eq(200)

      cy.task('saveResponse', {
        filename: 'signup_success.json',
        data: res.body
      })
    })
  })

  it('Crear usuario existente', () => {
    cy.request({
      method: 'POST',
      url: `${baseUrl}/signup`,
      body: { username: user, password },
      failOnStatusCode: false
    }).then(res => {
      expect(res.status).to.eq(200)
      expect(res.body.errorMessage).to.exist

      cy.task('saveResponse', {
        filename: 'signup_existing.json',
        data: res.body
      })
    })
  })

  it('Login correcto', () => {
    cy.request('POST', `${baseUrl}/login`, {
      username: user,
      password
    }).then(res => {
      expect(res.status).to.eq(200)
      expect(res.body).to.contain('Auth_token')

      cy.task('saveResponse', {
        filename: 'login_success.json',
        data: res.body
      })
    })
  })

  it('Login incorrecto', () => {
    cy.request({
      method: 'POST',
      url: `${baseUrl}/login`,
      body: { username: user, password: 'wrong' },
      failOnStatusCode: false
    }).then(res => {
      expect(res.status).to.eq(200)
      expect(res.body.errorMessage).to.exist

      cy.task('saveResponse', {
        filename: 'login_fail.json',
        data: res.body
      })
    })
  })

})
