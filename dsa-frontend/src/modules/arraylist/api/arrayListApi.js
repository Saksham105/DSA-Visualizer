import { executeOperations, loadDefaultOperations } from '../../../shared/api/client.js'

const ENDPOINT = '/api/arraylist/execute'
const DEFAULT_OPERATIONS_ENDPOINT = '/api/arraylist/getAllOperations'

/**
 * @param {{name: string, arguments: number[]}[]} operations
 * @returns {Promise<{steps: object[], totalSteps: number}>}
 */
export function executeArrayListOperations(operations) {
  return executeOperations(ENDPOINT, operations)
}

export function fetchDefaultOperations() {
  return loadDefaultOperations(DEFAULT_OPERATIONS_ENDPOINT)
}
